package org.example.DAO.Interface;

import org.example.Model.MenuItems;

import java.util.List;

public interface IMenuItem {
    void addItem(MenuItems item);

    void updateItem(MenuItems item);

    boolean deleteItem(int id);

    MenuItems findById(int id);

    List<MenuItems> findAll();
}
