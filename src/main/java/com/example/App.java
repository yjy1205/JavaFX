package com.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class App extends Application {
    @Override // Override the start method in the Application class
    public void start(Stage primaryStage) {
        // Create a pane and set its properties
        FlowPane pane = new FlowPane();

        // 设置内边距：上11，右12，下13，左14 (顺时针方向)
        pane.setPadding(new Insets(11, 12, 13, 454));

        // 设置水平间距和垂直间距
        pane.setHgap(55);
        pane.setVgap(5);

        // Place nodes in the pane
        // 第一步：先加入前三个组件（First Name标签，输入框，MI标签）
        // 对应书中代码第 19-20 行
        pane.getChildren().addAll(new Label("First Name:"),
                new TextField(), new Label("MI:"));

        // 第二步：单独创建 MI (中间名) 的输入框，因为要设置它的宽度
        // 对应书中代码第 21-22 行
        TextField tfMi = new TextField();
        tfMi.setPrefColumnCount(10); // 设置推荐宽度仅为1列（1个字符宽）

        // 第三步：把 MI 输入框和剩下的组件加进去
        // 对应书中代码第 23-24 行
        pane.getChildren().addAll(tfMi, new Label("Last Name:"),
                new TextField());

        // Create a scene and place it in the stage
        // 创建场景，设置大小为 200x250
        Scene scene = new Scene(pane, 2500, 250);

        primaryStage.setTitle("ShowFlowPane"); // Set the stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage
    }

    // 标准的 main 方法，用于启动 JavaFX 应用
    public static void main(String[] args) {
        launch(args);
    }
}