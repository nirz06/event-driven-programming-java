package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class DragDropDemo extends Application {
    @Override
    public void start(Stage primaryStage) {
        Label source = new Label("Drag this");
        Label target = new Label("Drop here");

        source.setStyle("-fx-padding: 10; -fx-border-color: blue;");
        target.setStyle("-fx-padding: 30; -fx-border-color: green;");

        source.setOnDragDetected(event -> {
            Dragboard dragboard = source.startDragAndDrop(TransferMode.COPY);
            ClipboardContent content = new ClipboardContent();
            content.putString(source.getText());
            dragboard.setContent(content);
            event.consume();
        });

        target.setOnDragOver(event -> {
            if (event.getDragboard().hasString()) {
                event.acceptTransferModes(TransferMode.COPY);
            }
            event.consume();
        });

        target.setOnDragEntered(event -> {
            if (event.getGestureSource() != target
                    && event.getDragboard().hasString()) {
                target.setTextFill(Color.RED);
            }
        });

        target.setOnDragExited(event -> target.setTextFill(Color.BLACK));

        target.setOnDragDropped(event -> {
            Dragboard dragboard = event.getDragboard();
            boolean successful = false;
            if (dragboard.hasString()) {
                target.setText("Dropped: " + dragboard.getString());
                successful = true;
                source.setDisable(true);
            }
            event.setDropCompleted(successful);
            event.consume();
        });

        HBox sourceRow = new HBox(20, source);
        VBox root = new VBox(30, sourceRow, target);
        root.setStyle("-fx-padding: 40;");

        primaryStage.setTitle("Drag and Drop Demo");
        primaryStage.setScene(new Scene(root, 400, 300));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
