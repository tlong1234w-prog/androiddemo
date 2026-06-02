package com.example.myhome.model;

public class SessionManager {
    public static int userId = -1;
    public static String userName = null;
    public static String email = null;
    public static String password = null;

    public static void clear(){
        userId = -1;
        userName = null;
        password = null;
        email = null;
    }
}
