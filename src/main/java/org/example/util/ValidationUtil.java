package org.example.util;

public class ValidationUtil {
    public static boolean isEmpty(String s){
        return s==null || s.trim().isEmpty();
    }
    public static boolean validPhone(String phone){
        return phone.matches("\\d{10}");
    }
    public static boolean validPassword(String pass){
        return pass.length() >=6;
    }
}
