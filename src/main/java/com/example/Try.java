package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Try extends Application {
    @Override
    public void start(Stage stage) {
        CheckBox cbMale = new CheckBox("男");
        CheckBox cbFemale = new CheckBox("女");

        VBox root = new VBox(10, cbMale, cbFemale);

        stage.setScene(new Scene(root, 200, 120));
        stage.setTitle("CheckBox");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

