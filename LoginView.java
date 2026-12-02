package views;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class LoginView extends VBox {

    private TextField usernameField;
    private PasswordField passwordField;
    private Label message;

    public LoginView(Runnable loginAction) {

        setSpacing(15);
        setPadding(new Insets(40));
        setAlignment(Pos.CENTER);
        setStyle("-fx-background-color: #f1f5f9;");

        Label title = new Label("BANKING SYSTEM");
        title.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #123b68;");

        Label subtitle = new Label("Customer Login");

        usernameField = new TextField();
        usernameField.setPromptText("Enter Username");
        usernameField.setMaxWidth(300);

        passwordField = new PasswordField();
        passwordField.setPromptText("Enter Password");
        passwordField.setMaxWidth(300);

        Button loginButton = new Button("LOGIN");
        loginButton.setMaxWidth(300);
        loginButton.setStyle("-fx-background-color: #123b68; -fx-text-fill: white;");

        message = new Label();

        loginButton.setOnAction(e -> loginAction.run());

        getChildren().addAll(
            title,
            subtitle,
            usernameField,
            passwordField,
            loginButton,
            message
        );
    }

    public String getUsername() {
        return usernameField.getText();
    }

    public String getPassword() {
        return passwordField.getText();
    }

    public void setMessage(String text) {
        message.setText(text);
    }
}