package com.hw9;

import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.application.Application;

public class 转换器good extends Application{
    @Override
    public void start(Stage stage){
        Label mile = new Label("Mile");
        TextField tfMile = new TextField();
        tfMile.setAlignment(Pos.CENTER_RIGHT);

        Label KM = new Label("kilometer");
        TextField tfKM = new TextField();
        tfKM.setAlignment(Pos.CENTER_RIGHT);

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(10));
        grid.setHgap(10);
        grid.setVgap(10);

        grid.add(mile,0,0);
        grid.add(tfMile,1,0);
        grid.add(KM,0,1);
        grid.add(tfKM,1,1);

        tfMile.setOnAction(e->{
            try{
                double val = Double.parseDouble(tfMile.getText());
                tfKM.setText(String.format("%.4f",val*1.609344));
            }catch(Exception ex){
                tfKM.setText("Error");
            }
        });
        tfKM.setOnAction(e->{
            try{
                double val = Double.parseDouble(tfKM.getText());
                tfMile.setText(String.format("%.4f",val/1.609344));
            }catch(Exception ex){
                tfMile.setText("Error");
            }
        });
        Scene scene = new Scene(grid,300,120);
        stage.setTitle("转换器");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args){
        launch(args);
    }
}
