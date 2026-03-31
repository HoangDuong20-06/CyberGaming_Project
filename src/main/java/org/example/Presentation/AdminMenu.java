package org.example.Presentation;

import org.example.util.InputUtil;
import org.example.util.SessionUtil;

public class AdminMenu {

    private PCManagement pcMenu = new PCManagement();
    private MenuItemManagement foodMenu = new MenuItemManagement();

    public void start() {

        while (true) {
            System.out.println("""
                    ========== ADMIN MENU ==========
                    1. Computer Management
                    2. Food & Drink Management
                    3. Logout
                    ================================
                    """);
            int choice = InputUtil.getInt("Choose:");
            switch (choice) {

                case 1:
                    pcMenu.start();
                    break;

                case 2:
                    foodMenu.start();
                    break;
                case 3:
                    SessionUtil.logout();
                    System.out.println("Logged out!");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}