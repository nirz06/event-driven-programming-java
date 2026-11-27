package com.university;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.StackPane;

import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class MainController {
    @FXML private StackPane contentArea;

    private final ScheduledExecutorService scheduler =
            Executors.newSingleThreadScheduledExecutor();
    private StudentController studentController;

    @FXML
    public void initialize() throws Exception {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/university/StudentView.fxml"));
        Parent studentView = loader.load();
        contentArea.getChildren().setAll(Collections.singletonList(studentView));
        studentController = loader.getController();

        scheduler.scheduleAtFixedRate(() -> {
            System.out.println("Heartbeat: university system is running");
            Platform.runLater(() -> {
                if (studentController != null) {
                    studentController.refreshFromScheduler();
                }
            });
        }, 5, 5, TimeUnit.SECONDS);

        Platform.runLater(() ->
                contentArea.getScene().getWindow().setOnCloseRequest(event -> shutdown()));
    }

    private void shutdown() {
        scheduler.shutdownNow();
        if (studentController != null) {
            studentController.shutdown();
        }
    }
}
