package org.example.Presentation;

import org.example.util.SessionUtil;

import java.util.Scanner;

public class MenuController {
    private static Scanner sc = new Scanner(System.in);
    public static void start() {
        while (SessionUtil.getCurrentUser() != null) {

            if (SessionUtil.isAdmin()) {
                new AdminMenu().start();
            }
            else if (SessionUtil.isStaff()) {
                new StaffMenu().start();
            }
            else if (SessionUtil.isCustomer()) {
                new CustomerMenu().start();
            }
        }
        System.out.println("Back to Login Menu...");
    }
}
