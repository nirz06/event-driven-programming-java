package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class EventPropagationDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Button button = new Button("Click Me");
        StackPane root = new StackPane(button);

        root.addEventFilter(javafx.scene.input.MouseEvent.MOUSE_CLICKED,
                event -> System.out.println("1. Root filter (capture)"));

        button.setOnMouseClicked(event ->
                System.out.println("2. Button handler"));

        root.setOnMouseClicked(event ->
                System.out.println("3. Root handler (bubble)"));

        primaryStage.setTitle("Event Propagation Demo");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
