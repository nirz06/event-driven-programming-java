package edu.wk6;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * Week 6, Activity 5: a simple SaaS-style dashboard.
 */
public class DashboardApp extends Application {

    @Override
    public void start(Stage stage) {
        Label brand = new Label("MyDashboard");
        brand.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        Label user = new Label("Welcome, Admin");

        HBox topBar = new HBox(10, brand, spacer, user);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(12, 16, 12, 16));
        topBar.setStyle("-fx-background-color: #f4f6f8;");

        VBox sidebar = new VBox(8);
        sidebar.setPadding(new Insets(12));
        sidebar.setStyle("-fx-background-color: #263238;");
        sidebar.getChildren().addAll(
                sidebarButton("Dashboard"),
                sidebarButton("Users"),
                sidebarButton("Reports"),
                sidebarButton("Settings"));

        HBox cards = new HBox(20);
        cards.setAlignment(Pos.CENTER);
        cards.setPadding(new Insets(20));
        cards.getChildren().addAll(
                statCard("Users", "1,250"),
                statCard("Revenue", "$24,500"),
                statCard("Orders", "320"));

        VBox content = new VBox(10,
                new Label("Overview"),
                cards);
        content.setPadding(new Insets(20));

        BorderPane root = new BorderPane();
        root.setTop(topBar);
        root.setLeft(sidebar);
        root.setCenter(content);

        stage.setTitle("SaaS Dashboard");
        stage.setScene(new Scene(root, 800, 500));
        stage.show();
    }

    private Button sidebarButton(String text) {
        Button button = new Button(text);
        button.setMaxWidth(Double.MAX_VALUE);
        button.setStyle("-fx-background-color: transparent; -fx-text-fill: white;");
        return button;
    }

    private VBox statCard(String title, String value) {
        Label titleLabel = new Label(title);
        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        VBox card = new VBox(8, titleLabel, valueLabel);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(20));
        card.setPrefSize(180, 120);
        card.setStyle("-fx-background-color: white; "
                + "-fx-border-color: #d6d6d6; "
                + "-fx-background-radius: 8; "
                + "-fx-border-radius: 8;");
        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
