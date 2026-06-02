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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

import com.example.myhome.Detail;
import com.example.myhome.R;
import com.example.myhome.Shop;
import com.example.myhome.model.Category;
import com.example.myhome.model.Product;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    private String mParam1;
    private String mParam2;

    public HomeFragment() {

    }

    public static HomeFragment newInstance(String param1, String param2) {

        HomeFragment fragment = new HomeFragment();

        Bundle args = new Bundle();

        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);

        fragment.setArguments(args);

        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_home,
                container,
                false
        );

        LinearLayout categoryContainer =
                view.findViewById(R.id.categoryContainer);

        LinearLayout productContainer =
                view.findViewById(R.id.containerProducts);

        // Connect See All in Shop section to ShopActivity
        TextView tvSeeAllShop = view.findViewById(R.id.tvSeeAllShop);
        if (tvSeeAllShop != null) {
            tvSeeAllShop.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(getContext(), Shop.class);
                    startActivity(intent);
                }
            });
        }

        getCategory(new OnCategoryLoaded() {
            @Override
            public void onLoaded(List<Category> categoryList) {
                if (categoryContainer != null) {
                    categoryContainer.removeAllViews();
                    for (Category c : categoryList) {

                        View itemCategory = inflater.inflate(
                                R.layout.item_category,
                                categoryContainer,
                                false
                        );

                        TextView categoryName =
                                itemCategory.findViewById(R.id.nameCategory);

                        ImageView categoryImage =
                                itemCategory.findViewById(R.id.imgCategory);

                        categoryName.setText(c.getCategory());

                        Bitmap bitmap =
                                convertImage(c.getImageBase64());

                        if (bitmap != null) {
                            categoryImage.setImageBitmap(bitmap);
                        }

                        categoryContainer.addView(itemCategory);
                    }
                }
            }
        });

        getProducts(new OnProductLoaded() {
            @Override
            public void onLoaded(List<Product> productList) {
                if (productContainer != null) {
                    productContainer.removeAllViews();
                    for (Product p : productList) {

                        View itemProduct = inflater.inflate(
                                R.layout.item_product,
                                productContainer,
                                false
                        );

                        TextView pName =
                                itemProduct.findViewById(R.id.productname);

                        ImageView pImage =
                                itemProduct.findViewById(R.id.imgProduct);

                        TextView pDescription =
                                itemProduct.findViewById(R.id.description);

                        TextView pPrice =
                                itemProduct.findViewById(R.id.price);

                        TextView pQty =
                                itemProduct.findViewById(R.id.qty);

                        pName.setText(p.getName());

                        Bitmap bitmap =
                                convertImage(p.getImageBase64());

                        if (bitmap != null) {
                            pImage.setImageBitmap(bitmap);
                        }

                        if (pDescription != null) pDescription.setText(p.getDescription());

                        pPrice.setText(p.getPrice() + " đ");

                        if (pQty != null) pQty.setText(String.valueOf(p.getQty()));

                        View btn_product = itemProduct.findViewById(R.id.btn_product);
                        if (btn_product != null) {
                            btn_product.setOnClickListener(new View.OnClickListener() {
                                @Override
                                public void onClick(View v) {
                                    Intent intent = new Intent(getContext(), Detail.class);
                                    intent.putExtra("selected product", (Serializable) p);
                                    startActivity(intent);
                                }
                            });
                        }
                        productContainer.addView(itemProduct);
                    }
                }
            }
        });

        return view;
    }

    public Bitmap convertImage(String base64String) {

        if (base64String == null || base64String.isEmpty()) {

            Log.e(
                    "ConvertImage",
                    "Base64 string is null or empty"
            );

            return null;
        }

        try {

            byte[] decodedBytes =
                    Base64.decode(base64String, Base64.DEFAULT);

            return BitmapFactory.decodeByteArray(
                    decodedBytes,
                    0,
                    decodedBytes.length
            );

        } catch (IllegalArgumentException e) {

            Log.e(
                    "ConvertImage",
                    "Base64 decode error: " + e.getMessage()
            );

        } catch (Exception e) {

            Log.e(
                    "ConvertImage",
                    "Unknown error: " + e.getMessage()
            );
        }

        return null;
    }

    public interface OnCategoryLoaded {
        void onLoaded(List<Category> categoryList);
    }

    public interface OnProductLoaded {
        void onLoaded(List<Product> productList);
    }

    public void getCategory(OnCategoryLoaded callback) {

        APICaller caller =
                new APICaller(getContext());

        caller.getItems(
                "/ProductCategory/GetAll",
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        List<Category> categoryList =
                                new ArrayList<>();

                        try {

                            JSONArray jsonArray =
                                    new JSONArray(response);

                            for (int i = 0;
                                 i < jsonArray.length();
                                 i++) {
                                try {
                                    JSONObject obj =
                                            jsonArray.getJSONObject(i);

                                    int id =
                                            obj.getInt("id");

                                    String categoryName =
                                            obj.optString("category", "Unknown");

                                    String imageName = "";
                                    String imageBase64 = "";

                                    if (!obj.isNull("image")) {
                                        JSONObject image =
                                                obj.getJSONObject("image");
                                        imageName = image.optString("name", "");
                                        imageBase64 = image.optString("image", "");
                                    }

                                    Category category =
                                            new Category(
                                                    id,
                                                    categoryName,
                                                    imageName,
                                                    imageBase64
                                            );

                                    categoryList.add(category);
                                } catch (JSONException e) {
                                    Log.e("PRODUCT", "Bỏ qua 1 category lỗi: " + e.getMessage());
                                }
                            }

                            callback.onLoaded(categoryList);

                        } catch (JSONException e) {

                            Log.e(
                                    "PRODUCT",
                                    "Lỗi đọc JSON: "
                                            + e.getMessage()
                            );
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Log.e(
                                "PRODUCT",
                                "Lỗi API: " + error
                        );
                    }
                }
        );
    }

    public void getProducts(OnProductLoaded callback) {

        APICaller caller =
                new APICaller(getContext());

        caller.getItems(
                "/products/getall",
                null,
                new APICaller.OnRawResponse() {

                    @Override
                    public void onSuccess(String response) {

                        List<Product> productList =
                                new ArrayList<>();

                        try {

                            JSONArray jsonArray =
                                    new JSONArray(response);

                            for (int i = 0;
                                 i < jsonArray.length();
                                 i++) {
                                try {
                                    JSONObject obj =
                                            jsonArray.getJSONObject(i);

                                    int id =
                                            obj.getInt("id");

                                    String name =
                                            obj.optString("name", "Unknown Product");

                                    String description =
                                            obj.optString("description", "");

                                    String price =
                                            obj.optString("price", "0");

                                    int qty =
                                            obj.optInt("qty", 0);

                                    String imageBase64 = "";

                                    if (!obj.isNull("image")) {
                                        JSONObject image =
                                                obj.getJSONObject("image");
                                        imageBase64 = image.optString("image", "");
                                    }

                                    Product product =
                                            new Product(
                                                    id,
                                                    name,
                                                    description,
                                                    price,
                                                    qty,
                                                    imageBase64
                                            );

                                    productList.add(product);
                                } catch (JSONException e) {
                                    Log.e("PRODUCT", "Bỏ qua 1 sản phẩm lỗi: " + e.getMessage());
                                }
                            }

                            callback.onLoaded(productList);

                        } catch (JSONException e) {

                            Log.e(
                                    "PRODUCT",
                                    "JSON error: "
                                            + e.getMessage()
                            );
                        }
                    }

                    @Override
                    public void onError(String error) {

                        Log.e(
                                "PRODUCT",
                                "API error: " + error
                        );
                    }
                }
        );
    }
}
