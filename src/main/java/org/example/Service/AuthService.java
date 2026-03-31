package org.example.Service;


import org.example.DAO.Interface.IUser;
import org.example.DAO.iplm.UserDAO;
import org.example.ENUM.Role;
import org.example.Model.User;
import org.example.util.PasswordUtil;
import org.example.util.SessionUtil;
import org.example.util.ValidationUtil;

public class AuthService {
    private IUser userDAO = new UserDAO();
    public void register(String username,String password, String fullname,String phone){
        if(ValidationUtil.isEmpty(username)
                || ValidationUtil.isEmpty(password))
            throw new RuntimeException("Empty field!");
        if(!ValidationUtil.validPassword(password))
            throw new RuntimeException("Password >=6 chars");
        if(userDAO.findByUsername(username)!=null)
            throw new RuntimeException("Username existed!");
        User user = new User();
        user.setUsername(username);
        user.setPassword(PasswordUtil.hashPassword(password));
        user.setFullname(fullname);
        user.setPhonenumber(phone);
        user.setRole(Role.USER);

        userDAO.register(user);

        System.out.println("Register success!");
    }
    public User login(String username,String password){
        String hashedPassword = PasswordUtil.hashPassword(password);
        User user = userDAO.login(username, hashedPassword);
        if(user == null)
            throw new RuntimeException("Login failed!");
        SessionUtil.login(user);
        System.out.println("Login success as " + user.getRole());
        return user;
    }
}
