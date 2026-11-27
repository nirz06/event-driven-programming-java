package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UnidirectionalDemo extends Application {
    @Override
    public void start(Stage stage) {
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        Label greetingLabel = new Label();
        greetingLabel.textProperty().bind(
                nameField.textProperty().concat(", welcome!")
        );

        VBox root = new VBox(10, new Label("Name:"), nameField, greetingLabel);
        root.setPadding(new Insets(20));

        stage.setTitle("Unidirectional Binding");
        stage.setScene(new Scene(root, 300, 160));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
