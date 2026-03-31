package org.example.Presentation;

import org.example.util.InputUtil;
import org.example.util.SessionUtil;

public class StaffMenu {
    public void start() {
        System.out.println("===== STAFF MENU =====");
        System.out.println("1. Assign Computer");
        System.out.println("2. Deposit For Customer");
        System.out.println("3. Receive Order");
        System.out.println("4. View All Bookings");
        System.out.println("5. View Pending Food Orders");
        System.out.println("6. Logout");

        int choice = InputUtil.getInt("Choose:");

        switch (choice) {

            case 1:
                System.out.println("Assign PC...");
                break;

            case 2:
                System.out.println("Deposit...");
                break;

            case 3:
                System.out.println("Receive Order...");
                break;
            case 4:

                break;

            case 5:

                break;

            case 6:
                SessionUtil.logout();
                System.out.println("Logged out!");
                return;

            default:
                System.out.println("Invalid choice!");
        }
    }
}
