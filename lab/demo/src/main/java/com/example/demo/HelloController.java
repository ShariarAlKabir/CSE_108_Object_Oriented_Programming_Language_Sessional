package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;

public class HelloController {
    Button file_button=new Button();
    @FXML
    private Label welcomeText;
    Stage primary_Stage = new Stage();
    FileChooser abcd=new FileChooser();
public void func(){
    System.out.println("Hello,world");
    abcd.setTitle("Finding the file");
    abcd.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text file","*.txt"));
    File f1=abcd.showOpenDialog(primary_Stage);
    FileInputStream st1=null;
    try {
        st1=new FileInputStream(f1);
    } catch (Exception e){
        ;
    }
}
    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}