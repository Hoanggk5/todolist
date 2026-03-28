package controller;

import dao.UserDAO;
import model.User;

public class UserController {
    UserDAO dao = new UserDAO();

    public User login(String username, String password) {
        return dao.login(username, password);
    }

    public boolean register(User u) {
        try {
            dao.register(u);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
