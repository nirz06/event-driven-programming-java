package com.example;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class ReactiveFormApp extends Application {
    @Override
    public void start(Stage stage) {
        TextField nameField = new TextField();
        nameField.setPromptText("Enter your name");

        TextField emailField = new TextField();
        emailField.setPromptText("Enter your email");

        TextArea bioField = new TextArea();
        bioField.setPromptText("Tell us about yourself");
        bioField.setPrefRowCount(4);
        bioField.setPrefColumnCount(30);

        Label characterCount = new Label();
        characterCount.textProperty().bind(
                bioField.textProperty().length().asString()
                        .concat(" / 150 characters")
        );

        Label previewLabel = new Label();
        previewLabel.textProperty().bind(
                Bindings.concat(
                        "Preview: ",
                        nameField.textProperty(),
                        "\n",
                        bioField.textProperty()
                )
        );

        BooleanBinding invalidForm = Bindings.createBooleanBinding(
                () -> nameField.getText().trim().isEmpty()
                        || emailField.getText().trim().isEmpty()
                        || !emailField.getText().contains("@")
                        || bioField.getText().length() > 150,
                nameField.textProperty(),
                emailField.textProperty(),
                bioField.textProperty()
        );

        Button submitButton = new Button("Submit");
        submitButton.disableProperty().bind(invalidForm);
        submitButton.setOnAction(event -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Registration Submitted");
            alert.setHeaderText("Registration successful");
            alert.setContentText(
                    "Thank you, " + nameField.getText().trim() + "!"
            );
            alert.showAndWait();
        });

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.addRow(0, new Label("Name:"), nameField);
        form.addRow(1, new Label("Email:"), emailField);
        form.addRow(2, new Label("Bio:"), bioField);
        form.add(characterCount, 1, 3);
        form.add(previewLabel, 1, 4);

        VBox root = new VBox(15, form, submitButton);
        root.setPadding(new Insets(20));

        stage.setTitle("Reactive Registration Form");
        stage.setScene(new Scene(root, 500, 360));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
