package com.example.stackpane;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        StackPane root = new StackPane();
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 300, 300);

        Button mal = new Button("Oscuridad");
        mal.setPrefSize(300, 300);
        mal.setStyle("-fx-background-color: #530757; -fx-text-fill: #FFC800");
        Button bien = new Button("Haz click aquí");
        bien.setPrefSize(75, 50);


        mal.setOnAction(e ->
        {
            bien.setVisible(false);
        });

        bien.setOnAction(e ->
        {
            mal.setVisible(false);

        });

        root.getChildren().addAll(mal, bien);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}
