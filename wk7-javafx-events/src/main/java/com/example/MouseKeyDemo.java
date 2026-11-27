package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class MouseKeyDemo extends Application {
    private static final double MIN_X = 20;
    private static final double MAX_X = 480;
    private static final double MIN_Y = 20;
    private static final double MAX_Y = 380;
    private static final double STEP = 15;

    @Override
    public void start(Stage primaryStage) {
        Pane root = new Pane();
        Circle circle = new Circle(250, 200, 20, Color.BLUE);
        Text coordinates = new Text(10, 20, "Mouse: (0, 0)");
        root.getChildren().addAll(coordinates, circle);

        root.setOnMouseMoved(event ->
                coordinates.setText(String.format("Mouse: (%.0f, %.0f)",
                        event.getX(), event.getY())));

        root.setFocusTraversable(true);
        root.setOnKeyPressed(event -> {
            KeyCode code = event.getCode();
            if (code == KeyCode.LEFT) {
                circle.setCenterX(Math.max(MIN_X, circle.getCenterX() - STEP));
            } else if (code == KeyCode.RIGHT) {
                circle.setCenterX(Math.min(MAX_X, circle.getCenterX() + STEP));
            } else if (code == KeyCode.UP) {
                circle.setCenterY(Math.max(MIN_Y, circle.getCenterY() - STEP));
            } else if (code == KeyCode.DOWN) {
                circle.setCenterY(Math.min(MAX_Y, circle.getCenterY() + STEP));
            }
        });

        primaryStage.setTitle("Mouse and Key Events");
        primaryStage.setScene(new Scene(root, 500, 400));
        primaryStage.show();
        root.requestFocus();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
