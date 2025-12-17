package com.hw9;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class 转换器 extends Application {
    @Override
    public void start(Stage primaryStage){
        Pane pane1 = new Pane();
        pane1.setPrefSize(60,60);

        Text t1 = new Text(10,20,"Mile");
        t1.setFont(Font.font("Times New Romans",14));
        Text t2 = new Text(10,73,"Kilometer");
        t2.setFont(Font.font("Times New Romans",14));

        TextField m1 = new TextField();
        TextField m2 = new TextField();
        m1.setPrefWidth(200);
        m2.setPrefWidth(200);
        //m1.setPrefSize(200,0);尽量不要写零
        //m2.setPrefSize(200,0);
        m1.setStyle("-fx-border-color:black;-fx-background-color:white;");
        m2.setStyle("-fx-border-color:black;-fx-background-color:white;");

        pane1.getChildren().addAll(t1,t2);
        VBox vbox = new VBox();
        vbox.setPadding(new Insets(0,0,0,20));
        vbox.setSpacing(30);
        vbox.getChildren().addAll(m1,m2);
/*
[ VBox ]
------------------
|   [ m1 输入框 ]  |
|        ⬇       |
|    30px 空隙    |  <-- 这就是 setSpacing(30)
|        ⬆       |
|   [ m2 输入框 ]  |
------------------



setPadding(new Insets(0,0,0,20)) —— 盒子内壁的厚度
这是所有 Region（Pane, VBox, HBox, Gridpane 等）都有的属性。
含义：内容 距离 盒子边缘 的距离。
记忆口诀：顺时针旋转（上、右、下、左） -> TRBL (Top, Right, Bottom, Left)。

Padding (内边距)：穿羽绒服。你自己变胖了，把原本紧贴你皮肤的东西撑开了。
代码： vbox.setPadding(...)
Margin (外边距)：疫情排队。你没有变胖，但你要求别人离你 1 米远。
代码： VBox.setMargin(m1, new Insets(10)) （这是给 m1 这个组件设置四周的外边距）
 */

        m1.setOnAction(e->{
            double mile = Double.parseDouble(m1.getText());
            double kilometer = mile * 1.609344; // 1 英里 ≈ 1.609 公里
            m2.setText(String.format("%.11f", kilometer)); // 格式化输出
        });

        m2.setOnAction(e->{
            double kilometer = Double.parseDouble(m2.getText());
            double mile = kilometer / 1.609344;
            m1.setText(String.format("%.11f", mile));
        });

        HBox ans = new HBox();
        ans.setPadding(new Insets(20));
        ans.getChildren().addAll(pane1,vbox);

        Scene scene = new Scene(ans,400,120);
        primaryStage.setTitle("转换器");
        primaryStage.setScene(scene);
        primaryStage.show();

    }
    public static void main(String[] args){
        launch(args);
    }
}
