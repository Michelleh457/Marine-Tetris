package com.example.marinetetris;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader startLoader = new FXMLLoader(getClass().getResource("start-view.fxml"));
        Scene startScene = new Scene(startLoader.load(), 1000, 800);


        //FXMLLoader gameLoader = new FXMLLoader(getClass().getResource("game-view.fxml"));
        //Scene gameScene = new Scene(gameLoader.load(), 1020, 1040);


        stage.setTitle("Marine Tetris!");
        stage.setScene(startScene);
        //stage.setScene(gameScene);
        stage.show();



    }



    public static void main(String[] args) {
        launch();
    }

}
