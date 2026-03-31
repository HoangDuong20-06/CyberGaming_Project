package org.example.Service;

import org.example.DAO.Interface.IMenuItem;
import org.example.DAO.iplm.MenuItemDAO;
import org.example.Model.MenuItems;
import org.example.util.InputUtil;
import org.example.util.ValidationUtil;

import java.util.List;

public class MenuItemService {
    private IMenuItem menuDAO = new MenuItemDAO();
    public void addItem() {

        String name = InputUtil.getString("Item name: ");

        if (ValidationUtil.isEmpty(name)) {
            System.out.println("Name cannot be empty!");
            return;
        }

        double price = InputUtil.getDouble("Price: ");
        int stock = InputUtil.getInt("Stock: ");

        MenuItems item = new MenuItems();
        item.setName(name);
        item.setPrice(price);
        item.setStock(stock);

        menuDAO.addItem(item);

        System.out.println("Item added!");
    }
    public void updateItem() {

        int id = InputUtil.getInt("Item ID: ");

        MenuItems item = menuDAO.findById(id);

        if (item == null) {
            System.out.println("Item not found!");
            return;
        }

        String name = InputUtil.getString("New name: ");
        double price = InputUtil.getDouble("New price: ");
        int stock = InputUtil.getInt("New stock: ");

        item.setName(name);
        item.setPrice(price);
        item.setStock(stock);

        menuDAO.updateItem(item);

        System.out.println("Updated!");
    }
    public void deleteItem() {

        int id = InputUtil.getInt("Item ID: ");
        System.out.print("Do you want to delete? (Y/N): ");
        String confirm = InputUtil.getString("").trim().toLowerCase();
        if (confirm.equals("y")) {
            boolean deleted = menuDAO.deleteItem(id);
            if (deleted) {
                System.out.println("Deleted!");
            } else {
                System.out.println("Not found item with ID: " + id);
            }
        } else {
            System.out.println("Cancel delete");
        }
    }
    public void viewMenu() {

        List<MenuItems> list = menuDAO.findAll();

        if (list.isEmpty()) {
            System.out.println("Menu empty!");
            return;
        }

        System.out.println("===== MENU LIST =====");

        for (MenuItems m : list) {
            System.out.printf(
                    "ID:%d | %s | %.0f VND | Stock:%d\n",
                    m.getId(),
                    m.getName(),
                    m.getPrice(),
                    m.getStock()
            );
        }
    }
    public void searchItem() {

        String keyword =
                InputUtil.getString("Search name: ").toLowerCase();

        List<MenuItems> list = menuDAO.findAll();

        list.stream()
                .filter(i ->
                        i.getName().toLowerCase().contains(keyword))
                .forEach(i ->
                        System.out.printf(
                                "ID:%d | %s | %.0f VND | Stock:%d\n",
                                i.getId(),
                                i.getName(),
                                i.getPrice(),
                                i.getStock()
                        ));
    }
}
