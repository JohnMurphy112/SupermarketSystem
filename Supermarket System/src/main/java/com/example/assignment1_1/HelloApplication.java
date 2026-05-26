package com.example.assignment1_1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import models.FloorArea;
import models.LinkedList;

import java.io.IOException;

public class HelloApplication extends Application {
    public static LinkedList<FloorArea> allFloorAreas=new LinkedList<>();
    public static Stage primaryStage;
    @Override
    public void start(Stage stage) throws IOException {
        primaryStage=stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("SupermarketView.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 500);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }
}


