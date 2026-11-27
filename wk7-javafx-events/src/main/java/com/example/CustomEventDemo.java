package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CustomEventDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        TextField username = new TextField();
        username.setPromptText("Username");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        Label status = new Label();
        Button login = new Button("Login");

        VBox root = new VBox(10, username, password, login, status);
        root.setPadding(new Insets(20));

        login.setOnAction(event -> {
            if (username.getText().isBlank()) {
                status.setText("Please enter a username.");
                return;
            }
            root.fireEvent(new LoginSuccessEvent(username.getText()));
        });

        root.addEventHandler(LoginSuccessEvent.LOGIN_SUCCESS, event ->
                status.setText("Welcome, " + event.getUsername() + "!"));

        primaryStage.setTitle("Custom Event Demo");
        primaryStage.setScene(new Scene(root, 320, 220));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
