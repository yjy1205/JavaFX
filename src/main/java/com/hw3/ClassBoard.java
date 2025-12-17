package com.hw3;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ClassBoard extends Application {
    @Override
    public void start(Stage primaryStage) {
        GridPane pane = new GridPane();

        // 8x8 循环
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Rectangle rect = new Rectangle(80, 80); // 每个格子的大小

                // 根据行列之和的奇偶性决定颜色
                if ((i + j) % 2 == 0) {
                    rect.setFill(Color.WHITE);
                } else {
                    rect.setFill(Color.BLACK);
                }

                // 添加到网格布局中 (Node, columnIndex, rowIndex)
                pane.add(rect, j, i);
            }
        }

        Scene scene = new Scene(pane);
        primaryStage.setTitle("Exercise14_07"); // 对应书中题号
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}