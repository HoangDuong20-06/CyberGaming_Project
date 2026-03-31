package org.example.Presentation;
import org.example.Service.AuthService;
import org.example.util.InputUtil;

public class LoginMenu {

    private AuthService auth = new AuthService();
    public void start(){
        while(true){
            System.out.println("""
                ===== CYBER GAMING =====
                1. Login
                2. Register
                3. Exit
                """);
            int c = InputUtil.getInt("Choose: ");
            switch(c){

                case 1 :
                    login();
                    break;
                case 2 :
                    register();
                    break;
                case 3 :
                    System.exit(0);
            }
        }
    }
    private void login(){
        String username = InputUtil.getString("Username: ");
        String password = InputUtil.getString("Password: ");
        try{
            auth.login(username,password);
            MenuController.start();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    private void register(){
        String username = InputUtil.getString("Username: ");
        String password = InputUtil.getString("Password: ");
        String fullname = InputUtil.getString("Full name: ");
        String phone = InputUtil.getString("Phone: ");
        try{
            auth.register(username,password,fullname,phone);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
}