package com.example;

import javafx.application.Application;
import javafx.beans.property.Property;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class 形状与属性绑定 extends Application {
    @Override
    public void start(Stage primaryStage){
        Pane pane = new Pane();

        Circle circle = new Circle(50,50,100);
        circle.setStroke(Color.RED);
        circle.setFill(Color.GREEN);
        //circle.setStyle("-fx-border-color:red;-fx-background-color:green");不可以
        /*
        Circle 不是 Region
        而是 Shape（javafx.scene.shape.Circle）

        所以：

        -fx-border-color
        -fx-background-color


         ❌ 对 Circle 完全不起作用

          这些 CSS 属性 只对 Region 及其子类有效（如 Pane、Button、Label 等）。
         */
        pane.getChildren().add(circle);

        circle.centerXProperty().bind(pane.widthProperty().divide(2));
        circle.centerYProperty().bind(pane.heightProperty().divide(2));

        circle.radiusProperty().bind(pane.widthProperty().divide(10));

        Scene scene = new Scene(pane,200,200);
        primaryStage.setTitle("绑定演示");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
