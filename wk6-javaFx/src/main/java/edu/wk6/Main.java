package edu.wk6;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Week 6, Activity 1: a small programmatic JavaFX application.
 */
public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Label message = new Label("Welcome to JavaFX!");
        Button button = new Button("Click Me");
        button.setOnAction(event -> message.setText("Hello, JavaFX!"));

        VBox root = new VBox(15, message, button);
        root.setAlignment(Pos.CENTER);

        stage.setTitle("Hello JavaFX");
        stage.setScene(new Scene(root, 400, 300));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
