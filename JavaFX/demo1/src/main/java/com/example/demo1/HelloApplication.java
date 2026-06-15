package com.example.demo1;


import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application  {
    Button button,button2;
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 500, 400);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
//        stage.setTitle("Shariar Al Kabir");
//        button=new Button();
//        button.setText("Click me");
//        button.setOnAction(this);
//        StackPane layout=new StackPane();
//        layout.getChildren().add(button);
//        Scene scene=new Scene(layout,320,250);
//        stage.setScene(scene);
//        stage.show();
//        button2=new Button();
//        button2.setText("click here");
    }

    public static void main(String[] args) {
        launch();
    }

//    @Override
//    public void handle(ActionEvent actionEvent) {
//        if(actionEvent.getSource()==button){
//            button.setText("I love Shithuuuu");
//        } else if (actionEvent.getSource()==button2) {
//            button2.setText("Why me??");
//        }
//    }
}