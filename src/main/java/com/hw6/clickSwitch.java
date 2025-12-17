package com.hw6;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class clickSwitch extends Application {

    private Label textLabel;
    @Override
    public void start(Stage primaryStage) {
        textLabel = new Label("Java is fun");
        textLabel.setFont(new Font("黑体",25));
        textLabel.setAlignment(Pos.CENTER);

        Button button = new Button("Click here");
        button.setOnAction(e->{
            if("Java is fun".equals(textLabel.getText())){
                textLabel.setText("Java is powerful");
            }else{
                textLabel.setText("Java is fun");
            }
        });
/*
普通的按钮点击	setOnAction (首选)
点击图片/文字/任意区域	setOnMouseClicked 初学者死记前两个
鼠标悬停变色/提示	setOnMouseEntered + setOnMouseExited
做画板/拖动窗口	setOnMousePressed + setOnMouseDragged
玩游戏/控制方向	setOnKeyPressed
阻止窗口直接关闭	setOnCloseRequest
 */
        BorderPane root = new BorderPane();
        root.setCenter(textLabel);//setCenter、setTop、setBottom、setLeft、setRight
        BorderPane.setAlignment(textLabel,Pos.CENTER);
        root.setBottom(button);
        BorderPane.setAlignment(button,Pos.CENTER);
/*
StackPane pane = new StackPane();

// 1. 先加一个红色的矩形
Rectangle rect = new Rectangle(100, 100, Color.RED);
pane.getChildren().add(rect);

// 2. 后加文字
Text text = new Text("我在上面");
pane.getChildren().add(text);
 */
        Scene scene = new Scene(root,300,180);
        primaryStage.setTitle("Text output");
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    public static void main(String[] args) {
        launch((args));
    }
}
