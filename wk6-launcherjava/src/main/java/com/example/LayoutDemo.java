package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LayoutDemo extends Application {

    @Override
    public void start(Stage stage) {
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.CENTER);
        topBar.setPadding(new Insets(12));
        topBar.setStyle("-fx-background-color: #2c3e50;");
        Label title = new Label("JavaFX Layout Demonstration");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        topBar.getChildren().add(title);

        VBox sidebar = new VBox(10);
        sidebar.setPadding(new Insets(12));
        sidebar.setPrefWidth(140);
        sidebar.setStyle("-fx-background-color: #ecf0f1;");
        sidebar.getChildren().addAll(
                new Button("Home"),
                new Button("Profile"),
                new Button("Settings")
        );

        GridPane content = new GridPane();
        content.setAlignment(Pos.CENTER);
        content.setHgap(10);
        content.setVgap(10);
        content.setPadding(new Insets(20));

        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 3; column++) {
                Label cell = new Label("Cell " + (row + 1) + "-" + (column + 1));
                cell.setAlignment(Pos.CENTER);
                cell.setPrefSize(120, 70);
                cell.setStyle("-fx-border-color: #7f8c8d; -fx-border-radius: 4;");
                content.add(cell, column, row);
            }
        }

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(sidebar);
        root.setCenter(content);

        stage.setTitle("JavaFX Layout Demonstration");
        stage.setScene(new Scene(root, 700, 500));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
