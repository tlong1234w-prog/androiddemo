package com.example.myhome;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.SessionManager;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.NumberFormat;
import java.util.Locale;

public class PaymentActivity extends AppCompatActivity {

    private TextView tvPaymentTotal;
    private TextView tvTotalQty;

    private Button btnConfirmPayment;

    private RadioButton rbCOD;
    private RadioButton rbBanking;

    private APICaller apiCaller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_payment);

        initViews();

        apiCaller = new APICaller(this);

        loadCartInfo();

        btnConfirmPayment.setOnClickListener(v -> {

            String paymentMethod;

            if (rbCOD.isChecked()) {

                paymentMethod = "COD";

            } else {

                paymentMethod = "BANKING";
            }

            Toast.makeText(
                    PaymentActivity.this,
                    "Thanh toán thành công bằng "
                            + paymentMethod,
                    Toast.LENGTH_SHORT
            ).show();

            clearCart();
            
            // Chuyển sang màn hình Success ngay sau khi xác nhận thanh toán
            Intent intent = new Intent(PaymentActivity.this, Success.class);
            startActivity(intent);
            finish();
        });
    }

    private void initViews() {

        tvPaymentTotal =
                findViewById(R.id.tvPaymentTotal);

        tvTotalQty =
                findViewById(R.id.tvTotalQty);

        btnConfirmPayment =
                findViewById(R.id.btnConfirmPayment);

        rbCOD =
                findViewById(R.id.rbCOD);

        rbBanking =
                findViewById(R.id.rbBanking);
    }

    private void loadCartInfo() {

        apiCaller.getItems(
                "/cart/get/" + SessionManager.userId,
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        try {

                            JSONObject obj =
                                    new JSONObject(response);

                            double totalPrice =
                                    obj.optDouble(
                                            "totalPrice",
                                            0
                                    );

                            int totalQty =
                                    obj.optInt(
                                            "totalQty",
                                            0
                                    );

                            NumberFormat formatter =
                                    NumberFormat.getInstance(
                                            new Locale("vi", "VN")
                                    );

                            tvPaymentTotal.setText(
                                    formatter.format(totalPrice)
                                            + "đ"
                            );

                            tvTotalQty.setText(
                                    totalQty + " sản phẩm"
                            );

                        } catch (JSONException e) {

                            e.printStackTrace();

                            Toast.makeText(
                                    PaymentActivity.this,
                                    "Lỗi dữ liệu cart",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Log.e(
                                "PAYMENT_ERROR",
                                error
                        );

                        Toast.makeText(
                                PaymentActivity.this,
                                "Không tải được giỏ hàng",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    private void clearCart() {

        // Lấy đúng cartId từ userId
        apiCaller.getItems(
                "/cart/get/" + SessionManager.userId,
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        try {

                            JSONObject cartObj =
                                    new JSONObject(response);

                            int cartId =
                                    cartObj.getInt("id");

                            deleteCartItems(cartId);

                        } catch (JSONException e) {

                            e.printStackTrace();

                            Toast.makeText(
                                    PaymentActivity.this,
                                    "Lỗi cart",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Toast.makeText(
                                PaymentActivity.this,
                                "Không lấy được cart",
                                Toast.LENGTH_SHORT
                        ).show();

                        Log.e(
                                "GET_CART_ERROR",
                                error
                        );
                    }
                }
        );
    }

    private void deleteCartItems(int cartId) {

        apiCaller.getItems(
                "/cart_items/get/" + cartId,
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        try {

                            JSONArray jsonArray =
                                    new JSONArray(response);

                            if (jsonArray.length() == 0) {

                                Toast.makeText(
                                        PaymentActivity.this,
                                        "Giỏ hàng trống",
                                        Toast.LENGTH_SHORT
                                ).show();

                                return;
                            }

                            // Xóa tuần tự
                            deleteItemSequentially(
                                    jsonArray,
                                    0
                            );

                        } catch (JSONException e) {

                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Toast.makeText(
                                PaymentActivity.this,
                                "Lỗi tải cart items",
                                Toast.LENGTH_SHORT
                        ).show();

                        Log.e(
                                "CART_ITEMS_ERROR",
                                error
                        );
                    }
                }
        );
    }

    private void deleteItemSequentially(
            JSONArray jsonArray,
            int index
    ) {

        try {

            // Xóa xong toàn bộ
            if (index >= jsonArray.length()) {

                updateCartAfterPayment();

                return;
            }

            JSONObject item =
                    jsonArray.getJSONObject(index);

            int itemId =
                    item.getInt("id");

            apiCaller.DeleteItem(
                    "/cart_items/remove/" + itemId,
                    new APICaller.OnRawResponse() {

                        @Override
                        public void onSuccess(String response) {

                            Log.d(
                                    "DELETE_SUCCESS",
                                    "Deleted item id = "
                                            + itemId
                            );

                            // Xóa item tiếp theo
                            deleteItemSequentially(
                                    jsonArray,
                                    index + 1
                            );
                        }

                        @Override
                        public void onError(String error) {

                            Toast.makeText(
                                    PaymentActivity.this,
                                    "Xóa sản phẩm thất bại",
                                    Toast.LENGTH_SHORT
                            ).show();

                            Log.e(
                                    "DELETE_ERROR",
                                    error
                            );
                        }
                    }
            );

        } catch (JSONException e) {

            e.printStackTrace();
        }
    }

    private void updateCartAfterPayment() {

        apiCaller.putData(
                "/cart/update/" + SessionManager.userId,
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        Toast.makeText(
                                PaymentActivity.this,
                                "Dữ liệu giỏ hàng đã được cập nhật!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }

                    @Override
                    public void onError(String error) {

                        Log.e(
                                "UPDATE_CART_ERROR",
                                error
                        );
                    }
                }
        );
    }
}
