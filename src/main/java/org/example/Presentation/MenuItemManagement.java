package org.example.Presentation;

import org.example.Service.MenuItemService;
import org.example.util.InputUtil;

public class MenuItemManagement {
    private MenuItemService menuService = new MenuItemService();
    public void start() {

        while (true) {

            System.out.println("""
                    --- FOOD & DRINK MANAGEMENT ---
                    1. Add Item
                    2. Update Item
                    3. Delete Item
                    4. View Menu
                    5. Search Item
                    6. Back
                    """);

            int c = InputUtil.getInt("Choose:");

            switch (c) {

                case 1:
                    menuService.addItem();
                    break;

                case 2:
                    menuService.updateItem();
                    break;

                case 3:
                    menuService.deleteItem();
                    break;

                case 4:
                    menuService.viewMenu();
                    break;

                case 5:
                    menuService.searchItem();
                    break;
                case 6:
                    return;

                default:
                    System.out.println("Invalid!");
            }
        }
    }
}
