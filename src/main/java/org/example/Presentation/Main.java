package org.example.Presentation;

import org.example.util.PasswordUtil;

public class Main {
    public static void main(String[] args) {
//        System.out.println(PasswordUtil.hashPassword("123456"));
        System.out.println("===== CYBER GAMING SYSTEM START =====");
        LoginMenu loginMenu = new LoginMenu();
        loginMenu.start();
    }
}