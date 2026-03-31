package org.example.util;

import org.example.ENUM.Role;
import org.example.Model.User;

public class SessionUtil {
    private static User currentUser;
    private static Integer currentBookingId;
    public static void login(User user){
        currentUser = user;
    }
    public static void logout(){
        currentUser = null;
    }
    public static User getCurrentUser(){
        return currentUser;
    }
    public static boolean isAdmin(){
        return currentUser != null && currentUser.getRole() == Role.ADMIN;
    }
    public static boolean isStaff(){
        return currentUser != null && currentUser.getRole() == Role.STAFF;
    }
    public static boolean isCustomer(){
        return currentUser != null && currentUser.getRole() == Role.USER;
    }
    public static void setCurrentBookingId(int bookingId) {
        currentBookingId = bookingId;
    }

    public static Integer getCurrentBookingId() {
        return currentBookingId;
    }
}
