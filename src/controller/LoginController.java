package controller;

import dao.UserDAO;

public class LoginController {

    UserDAO userDAO = new UserDAO();

    public boolean login(String username, String password) {

        if (username.isEmpty() || password.isEmpty()) {
            return false;
        }

        return userDAO.login(username, password);
    }
}