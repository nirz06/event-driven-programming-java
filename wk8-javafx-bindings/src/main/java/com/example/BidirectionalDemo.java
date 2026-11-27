package com.example;

import javafx.application.Application;
import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.converter.NumberStringConverter;

public class BidirectionalDemo extends Application {
    @Override
    public void start(Stage stage) {
        Slider slider = new Slider(0, 100, 50);
        slider.setShowTickLabels(true);
        slider.setShowTickMarks(true);

        TextField textField = new TextField("50");
        Bindings.bindBidirectional(
                textField.textProperty(),
                slider.valueProperty(),
                new NumberStringConverter()
        );

        VBox root = new VBox(10,
                new Label("Move the slider or edit the text:"),
                slider,
                textField);
        root.setPadding(new Insets(20));

        stage.setTitle("Bidirectional Binding");
        stage.setScene(new Scene(root, 350, 180));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
