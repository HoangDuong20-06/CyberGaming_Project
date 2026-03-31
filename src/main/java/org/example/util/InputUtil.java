package org.example.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputUtil {
    private static Scanner sc = new Scanner(System.in);
    public static String getString(String msg) {
        while (true) {
            try {
                System.out.print(msg);

                String input = sc.nextLine();

                if (input == null || input.trim().isEmpty()) {
                    System.out.println("Input cannot be empty!");
                    continue;
                }
                return input.trim();
            } catch (Exception e) {
                System.out.println("Invalid input! Please try again.");
                sc = new Scanner(System.in);
            }
        }
    }
    public static int getInt(String msg){
        while(true){
            try{
                System.out.print(msg);
                return Integer.parseInt(sc.nextLine());
            }catch(Exception e){
                System.out.println("Invalid number!");
            }
        }
    }
    public static double getDouble(String msg){
        while(true){
            try{
                System.out.print(msg);
                double d=Double.parseDouble(sc.nextLine());
                if(d>0) return d;
            }catch(Exception ignored){}
            System.out.println("Invalid amount!");
        }
    }
    public static LocalDateTime getDateTime(String msg) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        while (true) {
            try {
                System.out.print(msg + " (dd-MM-yyyy HH:mm): ");
                String input = sc.nextLine().trim();
                return LocalDateTime.parse(input, formatter);
            } catch (DateTimeParseException e) {
                System.out.println("Wrong format");
            }
        }
    }
}
