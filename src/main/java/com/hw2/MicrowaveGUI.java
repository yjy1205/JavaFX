package com.hw2;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class MicrowaveGUI extends Application {
    @Override
    public void start(Stage primaryStage) {
        Pane leftPane = new Pane();
        leftPane.setPrefSize(300,200);
        leftPane.setStyle("-fx-background-color:white;-fx-border-color:black;");

        Label foodLabel = new Label("Food to be placed here");
        foodLabel.setFont(Font.font("System",javafx.scene.text.FontWeight.BOLD,14));
        foodLabel.setLayoutX(80);
        foodLabel.setLayoutY(120);

        leftPane.getChildren().add(foodLabel);

        Label display = new Label("Time to be displayed here");
        display.setPrefWidth(200);
        display.setFont(Font.font(14));
        display.setStyle("-fx-border-color:green;-fx-background-color:red;-fx-padding:5");
        display.setAlignment(Pos.CENTER);

        GridPane keypad = new GridPane();
        keypad.setPadding(new Insets(5));
        keypad.setHgap(5);
        keypad.setVgap(5);
/*
       +---------------------------------------+
       |           (Padding = 5px)             |  <-- 这一圈空白就是 Padding
       |   +---------+           +---------+   |
       |   | 按钮 1  |  (Hgap)   | 按钮 2  |   |
       |   | (0,0)   | <------>  | (0,1)   |   |
       |   +---------+    5px    +---------+   |
       |                                       |
       |        ^                               |
       |        | (Vgap = 5px)                  |  <-- 这一条空白就是 Gap
       |        v                               |
       |                                       |
       |   +---------+           +---------+   |
       |   | 按钮 3  |           | 按钮 4  |   |
       |   | (1,0)   |           | (1,1)   |   |
       |   +---------+           +---------+   |
       |                                       |
       +---------------------------------------+
 */
        int num = 1;
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                Button btn = new Button(String.valueOf(num));//这行代码等价于：Button btn = new Button(num + "");但 String.valueOf(num) 更规范、更安全
                btn.setPrefSize(60,60);
                keypad.add(btn,col,row);
                num++;
            }
        }

        Button btn0 = new Button("0");
        btn0.setPrefSize(60,60);
        Button startBtn = new Button("Start");
        startBtn.setPrefSize(60, 60);
        Button stopBtn = new Button("Stop");
        stopBtn.setPrefSize(60, 60);

        keypad.add(btn0,0,3);
        keypad.add(startBtn,1,3);
        keypad.add(stopBtn,2,3);

        VBox rightPane = new VBox(5);
        rightPane.getChildren().addAll(display,keypad);

        HBox root = new HBox();
        root.setSpacing(0);
        root.setPadding(new Insets(0));
        root.getChildren().addAll(leftPane,rightPane);

        Scene scene = new Scene(root,500,300);
        primaryStage.setScene(scene);
        primaryStage.setTitle("The Front View of a Microwave Oven");
        primaryStage.show();













        /*
        // 整体布局
        HBox mainPane = new HBox();

        // 左侧：放置食物的按钮区域
        Button btnFood = new Button("Food to be placed here");
        btnFood.setPrefSize(200, 200); // 设置大一点的尺寸
        // 如果想让按钮填满高度，可以考虑绑定高度属性或使用BorderPane Center

        // 右侧：控制面板
        BorderPane controlPane = new BorderPane();

        // 右侧顶部：显示时间的文本框
        TextField txtTime = new TextField("Time to be displayed here");
        txtTime.setEditable(false);
        txtTime.setAlignment(Pos.CENTER_RIGHT);
        controlPane.setTop(txtTime);

        // 右侧中间：数字键盘
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        // 添加数字按钮 1-9
        for (int i = 0; i < 9; i++) {
            Button btn = new Button(String.valueOf(i + 1));
            btn.setPrefSize(40, 40);
            grid.add(btn, i % 3, i / 3);
        }
        // 添加 0, Start, Stop
        Button btn0 = new Button("0");
        Button btnStart = new Button("Start");
        Button btnStop = new Button("Stop");
        btn0.setPrefSize(40, 40);
        btnStart.setPrefSize(40, 40); // 实际可以宽一点，为了对齐简单设为一样
        btnStop.setPrefSize(40, 40);

        grid.add(btn0, 0, 3);
        grid.add(btnStart, 1, 3);
        grid.add(btnStop, 2, 3);

        controlPane.setCenter(grid);

        // 将左右两部分加入主面板
        mainPane.getChildren().addAll(btnFood, controlPane);

        Scene scene = new Scene(mainPane);
        primaryStage.setTitle("The Front View of a Microwave Oven");
        primaryStage.setScene(scene);
        primaryStage.show();

*/
    }
    public static void main(String[] args) {
        launch(args);
    }
}