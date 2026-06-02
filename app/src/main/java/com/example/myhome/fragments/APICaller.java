package com.example.myhome.fragments;

import android.content.Context;
import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.myhome.model.User;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.Map;

public class APICaller {

    private static final String TAG = "APICaller";
    private static final String BASE_URL = "http://172.20.10.4:8080";
    private final RequestQueue requestQueue;

    public APICaller(Context context) {
        requestQueue = Volley.newRequestQueue(context);
    }

    public void registerUser(User user, OnRawResponse callback) {
        String url = BASE_URL + "/user/register";
        JSONObject json = new JSONObject();
        try {
            json.put("firstName", user.getFirstName());
            json.put("lastName", user.getLastName());
            json.put("userName", user.getUserName());
            json.put("emailId", user.getEmailId());
            json.put("password", user.getPassword());
            json.put("active", true);
        } catch (JSONException e) {
            callback.onError("JSON_ERROR");
            return;
        }

        // Đăng ký dùng POST
        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> callback.onSuccess(response),
                error -> handleVolleyError(error, callback)) {
            @Override
            public byte[] getBody() {
                return json.toString().getBytes();
            }

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }
        };
        requestQueue.add(request);
    }

    public void Login(String account, String password, OnRawResponse callback) {
        String url = BASE_URL + "/user/login";
        JSONObject json = new JSONObject();
        try {
            json.put("userName", account);
            json.put("emailId", account);
            json.put("password", password);
        } catch (Exception e) { }

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> callback.onSuccess(response),
                error -> handleVolleyError(error, callback)) {
            @Override
            public byte[] getBody() {
                return json.toString().getBytes();
            }

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }
        };
        requestQueue.add(request);
    }

    public void updateUser(User user, OnRawResponse callback) {
        String url = BASE_URL + "/user/update";
        JSONObject json = new JSONObject();
        try {
            json.put("id", user.getId());
            json.put("firstName", user.getFirstName());
            json.put("lastName", user.getLastName());
            json.put("userName", user.getUserName());
            json.put("emailId", user.getEmailId());
            json.put("password", user.getPassword());
            json.put("active", true);
        } catch (JSONException e) {
            callback.onError("JSON_ERROR");
            return;
        }

        // Cập nhật dùng PUT để tránh lỗi 405
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.PUT, url, json,
                response -> callback.onSuccess(response.toString()),
                error -> handleVolleyError(error, callback)
        );
        requestQueue.add(request);
    }

    public void getItems(String endpoint, Map<String, String> params, OnRawResponse callback) {
        String fullUrl = BASE_URL + endpoint;
        StringRequest request = new StringRequest(Request.Method.GET, fullUrl,
                response -> callback.onSuccess(response),
                error -> handleVolleyError(error, callback)
        );
        request.setShouldCache(false);
        requestQueue.add(request);
    }

    /**
     * DeleteItem: Sử dụng phương thức GET để xóa item
     */
    public void DeleteItem(String endpoint, OnRawResponse callback) {
        String url = BASE_URL + endpoint;
        StringRequest request = new StringRequest(Request.Method.DELETE, url,
                response -> callback.onSuccess(response),
                error -> handleVolleyError(error, callback)
        );
        requestQueue.add(request);
    }

    public void addCart(String cartUrl, OnRawResponse onRawResponse) {
        String url = BASE_URL + cartUrl;
        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> onRawResponse.onSuccess(response),
                error -> handleVolleyError(error, onRawResponse)
        );
        requestQueue.add(request);
    }

    public void addCart(int method, String cartUrl, OnRawResponse onRawResponse) {
        String url = BASE_URL + cartUrl;
        StringRequest request = new StringRequest(method, url,
                response -> onRawResponse.onSuccess(response),
                error -> handleVolleyError(error, onRawResponse)
        );
        requestQueue.add(request);
    }

    public interface OnRawResponse {
        void onSuccess(String response);
        void onError(String error);
    }

    private void handleVolleyError(VolleyError error, OnRawResponse callback) {
        if (error.networkResponse != null) {
            try {
                String body = new String(error.networkResponse.data, "UTF-8");
                Log.e(TAG, "Server Error: " + body);
                callback.onError(body.isEmpty() ? "Mã lỗi: " + error.networkResponse.statusCode : body);
            } catch (Exception e) {
                callback.onError("Mã lỗi: " + error.networkResponse.statusCode);
            }
        } else {
            callback.onError("Lỗi kết nối mạng!");
        }
    }
    public void putData(
            String api,
            JSONObject jsonBody,
            OnRawResponse callback
    ) {

        String url = BASE_URL + api;

        JsonObjectRequest request =
                new JsonObjectRequest(
                        Request.Method.PUT,
                        url,
                        jsonBody,

                        response -> {

                            callback.onSuccess(
                                    response.toString()
                            );
                        },

                        error -> {

                            callback.onError(
                                    error.toString()
                            );
                        }
                );

        requestQueue.add(request);
    }
}
