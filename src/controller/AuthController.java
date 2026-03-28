package controller;

import dao.UserDAO;
import model.User;

public class AuthController {

    private UserDAO dao = new UserDAO();

    public User login(String username, String password) {
        return dao.login(username, password);
    }

    public boolean register(User user) {
        return dao.register(user);
    }
}
