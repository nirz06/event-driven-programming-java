package edu.wk6;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label statusLabel;

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        boolean validPassword = "password123".equals(password)
                || "password".equals(password)
                || "1234".equals(password);

        if ("admin".equals(username) && validPassword) {
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Login successful!");
        } else {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText("Invalid username or password.");
        }
    }
}
