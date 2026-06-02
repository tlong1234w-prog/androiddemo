package com.example.myhome;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.myhome.fragments.APICaller;
import com.example.myhome.model.Product;
import com.example.myhome.model.SessionManager;

public class Detail extends AppCompatActivity {

    private int valueq = 1;
    private int maxQty = 0;
    private int idproduct = 0; // Mặc định khởi tạo là 0 để kiểm tra an toàn

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        APICaller apiCaller = new APICaller(this);

        TextView textView = findViewById(R.id.nameproduct);
        ImageView img = findViewById(R.id.imgProduct);
        TextView description = findViewById(R.id.description);
        Button addcart = findViewById(R.id.addcart);
        TextView tvValue = findViewById(R.id.tvValue);
        Button btnIncrement = findViewById(R.id.btnIncrement);
        Button btnDecrement = findViewById(R.id.btnDecrement);

        // XỬ LÝ NHẬN DỮ LIỆU (Cập nhật log và cơ chế phòng vệ tự động)
        Product selectedProduct = null;
        if (getIntent() != null && getIntent().getExtras() != null) {
            if (getIntent().hasExtra("selected product")) {
                try {
                    // Nhận đối tượng Serializable
                    selectedProduct = (Product) getIntent().getSerializableExtra("selected product");
                } catch (Exception e) {
                    Log.e("DetailActivity", "Lỗi ép kiểu dữ liệu Product: " + e.getMessage());
                }

                if (selectedProduct != null) {
                    textView.setText(selectedProduct.getName());
                    description.setText(selectedProduct.getDescription());

                    Bitmap bitmap = convertImage(selectedProduct.getImageBase64());
                    if (bitmap != null) {
                        img.setImageBitmap(bitmap);
                    }

                    // Gán dữ liệu vào biến toàn cục
                    idproduct = selectedProduct.getId();
                    maxQty = selectedProduct.getQty();

                    // IN LOG ĐỂ KIỂM TRA TRONG LOGCAT ANDROID STUDIO
                    Log.d("DetailActivity", "=> NHẬN THÀNH CÔNG - ID Sản phẩm: " + idproduct + " | Tồn kho: " + maxQty);
                } else {
                    Log.e("DetailActivity", "=> LỖI: Đối tượng selected_product bị NULL sau khi nhận!");
                }
            } else {
                Log.e("DetailActivity", "=> LỖI: Không tìm thấy key 'selected_product' trong Intent!");
            }
        }

        // Sự kiện khi nhấn nút TĂNG số lượng chọn mua (+)
        btnIncrement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                valueq++;
                tvValue.setText(String.valueOf(valueq));
            }
        });

        // Sự kiện khi nhấn nút GIẢM số lượng chọn mua (-)
        btnDecrement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (valueq > 1) {
                    valueq--;
                    tvValue.setText(String.valueOf(valueq));
                }
            }
        });

        // Sự kiện khi nhấn nút "THÊM VÀO GIỎ HÀNG"
        addcart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // SỬA LỖI BẢO VỆ: Nếu idproduct bằng 0, chặn ngay không gửi lên Server để tránh lỗi 500
                if (idproduct <= 0) {
                    Toast.makeText(Detail.this, "Lỗi: Không tìm thấy ID sản phẩm hợp lệ, không thể thêm vào giỏ hàng!", Toast.LENGTH_LONG).show();
                    Log.e("DetailActivity", "Hành động bị hủy vì idproduct đang bằng: " + idproduct);
                    return;
                }

                String cartUrl = "/products/addtocart/" + String.valueOf(SessionManager.userId)
                        + "/" + String.valueOf(idproduct)
                        + "/" + String.valueOf(valueq);

                Log.d("DetailActivity", "=> Đang gửi API Request đến URL: " + cartUrl);

                apiCaller.addCart(com.android.volley.Request.Method.POST, cartUrl, new APICaller.OnRawResponse() {
                    @Override
                    public void onSuccess(String response) {
                        Toast.makeText(Detail.this, "Thêm vào giỏ hàng thành công!", Toast.LENGTH_SHORT).show();
                        finish();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(Detail.this, "Lỗi Server: " + error, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }

    public Bitmap convertImage(String base64String) {
        if (base64String == null || base64String.isEmpty()) {
            Log.e("ConvertImage", "Base64 string is null or empty");
            return null;
        }
        try {
            byte[] decodedBytes = Base64.decode(base64String, Base64.DEFAULT);
            return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
        } catch (IllegalArgumentException e) {
            Log.e("ConvertImage", "Base64 decode error: " + e.getMessage());
        } catch (Exception e) {
            Log.e("ConvertImage", "Unknown error: " + e.getMessage());
        }
        return null;
    }
}
