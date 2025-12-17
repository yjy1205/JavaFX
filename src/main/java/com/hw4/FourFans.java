package com.hw4;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class FourFans extends Application {
    @Override
    public void start(Stage primaryStage) {
        GridPane gridPane = new GridPane();
        gridPane.setPadding(new Insets(10));
        gridPane.setHgap(10);
        gridPane.setVgap(10);

        // 添加4个风扇到网格中
        gridPane.add(createFan(), 0, 0);
        gridPane.add(createFan(), 1, 0);
        gridPane.add(createFan(), 0, 1);
        gridPane.add(createFan(), 1, 1);

        Scene scene = new Scene(gridPane);
        primaryStage.setTitle("Exercise14_09");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 辅助方法：创建一个风扇面板
    private Pane createFan() {
        Pane fanPane = new Pane();
        fanPane.setPrefSize(200, 200); // 设定每个风扇区域的大小
        double centerX = 100; // 面板中心
        double centerY = 100;
        double radius = 80;
        // 1. 绘制外圆边框
        Circle circle = new Circle(centerX,centerY,radius);
        circle.setStroke(Color.RED);//边的颜色
        circle.setFill(Color.WHITE);

        fanPane.getChildren().add(circle);

        // 2. 绘制4个扇叶
        // 为了方便，我们在StackPane中添加一个Pane来绝对定位Arc，或者直接利用StackPane居中特性但需要调整Arc参数
        // 这里使用一个Pane来手动绘制内部结构更灵活，或者直接添加4个Arc



        for (int i = 0; i < 4; i++) {
            // 参数：中心X, 中心Y, 半径X, 半径Y, 起始角度, 跨越角度
            // 每个扇叶间隔90度，扇叶宽度大约30-35度
            Arc arc = new Arc(centerX,centerY,radius-10,radius-10,i*90+15,35);
            arc.setType(ArcType.ROUND); // 扇形模式
            arc.setFill(Color.BLACK); // 或红色，题目图示为黑白
            fanPane.getChildren().add(arc);
        }

        //fanPane.getChildren().add(circle);这里加的话会把扇叶覆盖
        return fanPane;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
