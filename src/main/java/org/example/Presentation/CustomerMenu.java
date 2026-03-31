package org.example.Presentation;

import org.example.util.InputUtil;
import org.example.util.SessionUtil;

public class CustomerMenu {
    private final CustomerHandler handler = new CustomerHandler();
    public void start() {
        System.out.println("""
            ===== CUSTOMER MENU =====
            1. Deposit Money
            2. Book Computer
            3. Order Food & Drink
            4. View PC List By Zone
            5. Logout
            """);
        int choice = InputUtil.getInt("Choose:");
        switch (choice) {
            case 1 :
                handler.deposit();
                break;
            case 2 :
                handler.bookPC();
                break;
            case 3 :
                handler.orderFood();
                break;
            case 4 :
                handler.viewAvailablePC();
                break;
            case 5 : {
                SessionUtil.logout();
                System.out.println("Logged out!");
                return;
            }
            default :
                System.out.println("Invalid choice!");
                break;
        }
    }
}
