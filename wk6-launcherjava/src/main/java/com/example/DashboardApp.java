package com.example;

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
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class DashboardApp extends Application {

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(createTopBar());
        root.setLeft(createSidebar());
        root.setCenter(createDashboard());

        stage.setTitle("SaaS Dashboard");
        stage.setScene(new Scene(root, 900, 600));
        stage.show();
    }

    private HBox createTopBar() {
        Label brand = new Label("CloudDesk");
        brand.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label user = new Label("Welcome, Admin");
        user.setStyle("-fx-text-fill: #dfe6e9;");

        HBox topBar = new HBox(12, brand, spacer, user);
        topBar.setAlignment(Pos.CENTER_LEFT);
        topBar.setPadding(new Insets(15, 20, 15, 20));
        topBar.setStyle("-fx-background-color: #243447;");
        return topBar;
    }

    private VBox createSidebar() {
        VBox sidebar = new VBox(8);
        sidebar.setPrefWidth(180);
        sidebar.setPadding(new Insets(18, 12, 18, 12));
        sidebar.setStyle("-fx-background-color: #eef2f5;");

        Label menu = new Label("MENU");
        menu.setStyle("-fx-text-fill: #7f8c8d; -fx-font-weight: bold;");

        Button overview = new Button("Overview");
        Button analytics = new Button("Analytics");
        Button customers = new Button("Customers");
        Button settings = new Button("Settings");

        for (Button button : new Button[]{overview, analytics, customers, settings}) {
            button.setMaxWidth(Double.MAX_VALUE);
            button.setAlignment(Pos.CENTER_LEFT);
            button.setStyle("-fx-background-color: transparent; -fx-padding: 10;");
        }
        overview.setStyle("-fx-background-color: #dce9f5; -fx-padding: 10;");

        sidebar.getChildren().addAll(menu, overview, analytics, customers, settings);
        return sidebar;
    }

    private VBox createDashboard() {
        Label heading = new Label("Overview");
        heading.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        HBox cards = new HBox(16);
        cards.setAlignment(Pos.CENTER);
        cards.setPadding(new Insets(16, 0, 16, 0));
        cards.getChildren().addAll(
                createMetricCard("Revenue", "$24,780", "#3498db"),
                createMetricCard("Users", "1,245", "#27ae60"),
                createMetricCard("Orders", "368", "#e67e22")
        );

        Label activity = new Label("Recent activity");
        activity.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        VBox activityPanel = new VBox(8);
        activityPanel.setPadding(new Insets(16));
        activityPanel.setStyle("-fx-background-color: white; -fx-border-color: #dfe6e9;"
                + "-fx-border-radius: 6; -fx-background-radius: 6;");
        activityPanel.getChildren().addAll(
                new Label("New customer registered"),
                new Label("Monthly report generated"),
                new Label("Payment received")
        );

        VBox dashboard = new VBox(12, heading, cards, activity, activityPanel);
        dashboard.setPadding(new Insets(24));
        dashboard.setStyle("-fx-background-color: #f7f9fb;");
        VBox.setVgrow(activityPanel, Priority.ALWAYS);
        return dashboard;
    }

    private StackPane createMetricCard(String title, String value, String color) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: #7f8c8d;");
        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        VBox content = new VBox(6, titleLabel, valueLabel);
        content.setAlignment(Pos.CENTER_LEFT);
        content.setPadding(new Insets(16));

        StackPane card = new StackPane(content);
        card.setPrefSize(180, 110);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle("-fx-background-color: white; -fx-border-color: " + color
                + "; -fx-border-width: 0 0 4 0; -fx-background-radius: 6;"
                + "-fx-border-radius: 6;");
        return card;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
