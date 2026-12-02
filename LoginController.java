package controllers;

import javafx.scene.Scene;
import model.Bank;
import model.Customer;
import views.LoginView;

public class LoginController {
    private final Scene scene;
    private final Bank bank;
    private final LoginView view;

    public LoginController(Scene scene, Bank bank) {
        this.scene = scene;
        this.bank = bank;
        this.view = new LoginView(() -> handleLogin());
    }

    public void show() {
        scene.setRoot(view);
    }

    private void handleLogin() {
        String username = view.getUsername().trim();
        String password = view.getPassword();

        if (username.isEmpty() || password.isEmpty()) {
            view.setMessage("Enter your username and password");
            return;
        }

        Customer customer = bank.login(username, password);
        if (customer == null) {
            view.setMessage("Invalid username or password");
        } else {
            new AccountController(scene, bank, customer).show();
        }
    }
}