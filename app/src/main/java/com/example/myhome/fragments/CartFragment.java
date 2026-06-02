package com.example.myhome.fragments;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.myhome.PaymentActivity;
import com.example.myhome.R;
import com.example.myhome.model.Cart;
import com.example.myhome.model.SessionManager;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

public class CartFragment extends Fragment {

    private LinearLayout cartProductContainer;

    private TextView tvTotalCartPrice;

    private Button btnCheckout;

    private APICaller apiCaller;

    private double totalCartPrice = 0;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {

        View view = inflater.inflate(
                R.layout.fragment_cart,
                container,
                false
        );

        apiCaller = new APICaller(getContext());

        cartProductContainer =
                view.findViewById(R.id.cartProductContainer);

        tvTotalCartPrice =
                view.findViewById(R.id.tvTotalCartPrice);

        btnCheckout =
                view.findViewById(R.id.btnCheckout);

        loadCartData();

        btnCheckout.setOnClickListener(v -> {

            if (totalCartPrice <= 0) {

                Toast.makeText(
                        getContext(),
                        "Giỏ hàng trống!",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            Intent intent =
                    new Intent(
                            getActivity(),
                            PaymentActivity.class
                    );

            startActivity(intent);
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        loadCartData();
    }

    private void loadCartData() {

        if (!isAdded() || getContext() == null) return;

        // Lấy cart trước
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

                            double totalPrice =
                                    cartObj.getDouble("totalPrice");

                            loadCartItems(cartId, totalPrice);

                        } catch (JSONException e) {

                            Log.e(
                                    "CartFragment",
                                    "Cart JSON error: "
                                            + e.getMessage()
                            );
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Log.e(
                                "CartFragment",
                                "Cart API error: " + error
                        );

                        Toast.makeText(
                                getContext(),
                                "Không tải được cart!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    private void loadCartItems(int cartId, double totalPrice) {

        apiCaller.getItems(
                "/cart_items/get/" + cartId,
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        if (!isAdded() || getContext() == null)
                            return;

                        cartProductContainer.removeAllViews();

                        totalCartPrice = totalPrice;

                        try {

                            JSONArray jsonArray =
                                    new JSONArray(response);

                            if (jsonArray.length() == 0) {

                                tvTotalCartPrice.setText("0đ");

                                return;
                            }

                            for (int i = 0;
                                 i < jsonArray.length();
                                 i++) {

                                JSONObject jsonObject =
                                        jsonArray.getJSONObject(i);

                                JSONObject productObj =
                                        jsonObject.optJSONObject(
                                                "product"
                                        );

                                if (productObj == null)
                                    continue;

                                String name =
                                        productObj.optString(
                                                "name",
                                                "Không có tên"
                                        );

                                double price =
                                        productObj.optDouble(
                                                "price",
                                                0
                                        );

                                int quantitySelected =
                                        jsonObject.optInt(
                                                "qty",
                                                1
                                        );

                                String imageBase64 = "";

                                JSONObject imageObj =
                                        productObj.optJSONObject(
                                                "image"
                                        );

                                if (imageObj != null) {

                                    imageBase64 =
                                            imageObj.optString(
                                                    "image",
                                                    ""
                                            );
                                }

                                View itemCart =
                                        LayoutInflater
                                                .from(getContext())
                                                .inflate(
                                                        R.layout.item_product,
                                                        cartProductContainer,
                                                        false
                                                );

                                TextView tvName =
                                        itemCart.findViewById(
                                                R.id.productname
                                        );

                                TextView tvPrice =
                                        itemCart.findViewById(
                                                R.id.price
                                        );

                                TextView tvQty =
                                        itemCart.findViewById(
                                                R.id.qty
                                        );

                                ImageView imgProduct =
                                        itemCart.findViewById(
                                                R.id.imgProduct
                                        );

                                tvName.setText(name);

                                tvPrice.setText(price + "đ");

                                tvQty.setText(
                                        "Số lượng: "
                                                + quantitySelected
                                );

                                Bitmap bitmap =
                                        convertImage(imageBase64);

                                if (bitmap != null) {

                                    imgProduct.setImageBitmap(
                                            bitmap
                                    );
                                }

                                cartProductContainer
                                        .addView(itemCart);
                            }

                            tvTotalCartPrice.setText(
                                    String.format(
                                            "%.0fđ",
                                            totalCartPrice
                                    )
                            );

                        } catch (JSONException e) {

                            Log.e(
                                    "CartFragment",
                                    "Item JSON error: "
                                            + e.getMessage()
                            );

                            Toast.makeText(
                                    getContext(),
                                    "Lỗi dữ liệu giỏ hàng!",
                                    Toast.LENGTH_SHORT
                            ).show();
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Log.e(
                                "CartFragment",
                                "Cart item API error: "
                                        + error
                        );

                        Toast.makeText(
                                getContext(),
                                "Không tải được sản phẩm!",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    public Bitmap convertImage(String base64String) {

        if (base64String == null
                || base64String.isEmpty()) {

            return null;
        }

        try {

            byte[] decodedBytes =
                    Base64.decode(
                            base64String,
                            Base64.DEFAULT
                    );

            return BitmapFactory.decodeByteArray(
                    decodedBytes,
                    0,
                    decodedBytes.length
            );

        } catch (Exception e) {

            Log.e(
                    "ConvertImage",
                    "Base64 error: "
                            + e.getMessage()
            );

            return null;
        }
    }

    public interface OnCartLoaded {

        void onLoaded(List<Cart> cartList);
    }
}