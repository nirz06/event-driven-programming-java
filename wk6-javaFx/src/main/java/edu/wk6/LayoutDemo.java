package edu.wk6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Week 6, Activity 2: demonstrates common JavaFX layout panes.
 */
public class LayoutDemo extends Application {

    @Override
    public void start(Stage stage) {
        Label title = new Label("Layout Demo");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        HBox top = new HBox(title);
        top.setAlignment(Pos.CENTER);
        top.setPadding(new Insets(10));

        VBox left = new VBox(10,
                new Button("Home"),
                new Button("Profile"),
                new Button("Settings"));
        left.setPadding(new Insets(10));

        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(10);
        form.setPadding(new Insets(20));
        form.addRow(0, new Label("Name:"), new TextField());
        form.addRow(1, new Label("Email:"), new TextField());

        BorderPane root = new BorderPane();
        root.setTop(top);
        root.setLeft(left);
        root.setCenter(form);

        stage.setTitle("JavaFX Layouts");
        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
