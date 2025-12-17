package com.hw7;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class 移动文本 extends Application {
    @Override
    public void start(Stage primaryStage){
        Pane textPane = new Pane();
        textPane.setStyle("-fx-border-color: black; -fx-background-color: white;");
        textPane.setPrefHeight(150);

        Text text = new Text(50,80,"Programming is fun");
        text.setFont(new Font("Arial",20));
        textPane.getChildren().add(text);

        HBox topBox = new HBox(10);
        topBox.setAlignment(Pos.CENTER);
        topBox.setStyle("-fx-padding: 10;");
        topBox.setSpacing(25);
        /*
+---------------- topBox (HBox) ----------------+
|                                               |
|           (这里是 10px 的内边距 Padding)        |
|                                               |
|   +----------+             +----------+       |
|   | Button A |   10px间距   | Button B |       |
|   +----------+  (Spacing)  +----------+       |
|                                               |
|           (这里是 10px 的内边距 Padding)        |
|                                               |
+-----------------------------------------------+

代码常量	中文含义	描述
Pos.TOP_LEFT	左上角	默认值。内容紧贴顶端和左端。
Pos.TOP_CENTER	顶部居中	紧贴顶端，但在水平方向居中。
Pos.TOP_RIGHT	右上角	紧贴顶端和右端。
Pos.CENTER_LEFT	左侧居中	垂直方向居中，但紧贴左端。
Pos.CENTER	正居中	垂直和水平方向都居中（你之前用的）。
Pos.CENTER_RIGHT	右侧居中	垂直方向居中，但紧贴右端。
Pos.BOTTOM_LEFT	左下角	紧贴底端和左端。
Pos.BOTTOM_CENTER	底部居中	紧贴底端，但在水平方向居中。
Pos.BOTTOM_RIGHT	右下角	紧贴底端和右端。
+--------------------------------------------------+
| TOP_LEFT          TOP_CENTER           TOP_RIGHT |
|                                                  |
| CENTER_LEFT         CENTER          CENTER_RIGHT |
|                                                  |
| BOTTOM_LEFT      BOTTOM_CENTER      BOTTOM_RIGHT |
+--------------------------------------------------+
        */
        RadioButton rbRed = new RadioButton("red");
        RadioButton rbYellow = new RadioButton("Yellow");
        RadioButton rbBlack = new RadioButton("Black");
        RadioButton rbOrange = new RadioButton("Orange");
        RadioButton rbGreen = new RadioButton("Green");

        ToggleGroup group = new ToggleGroup();
        rbRed.setToggleGroup(group);
        rbYellow.setToggleGroup(group);
        rbBlack.setToggleGroup(group);
        rbOrange.setToggleGroup(group);
        rbGreen.setToggleGroup(group);

        topBox.getChildren().addAll(rbRed,rbYellow,rbBlack,rbOrange,rbGreen);
        //add每次只能加一个 addAll可以全加

        group.selectedToggleProperty().addListener((observable,oldValue,newValue)->{
            if (newValue!= null){
                RadioButton selectedBtn = (RadioButton)newValue;
                String colorName = selectedBtn.getText();

                switch(colorName){
                    case "red":
                        text.setFill(Color.RED);
                        break;
                    case "Yellow":
                        text.setFill(Color.YELLOW);
                        break;
                    case "Black":
                        text.setFill(Color.BLACK);
                        break;
                    case "Orange":
                        text.setFill(Color.ORANGE);
                        break;
                    case "Green":
                        text.setFill(Color.GREEN);
                        break;
                }
            }
        });
        rbBlack.setSelected(true);
                        /*
                为什么要强转？
ToggleGroup 管理的是 Toggle 接口，所以 newValue 的类型是通用的 Toggle。
但是，Toggle 接口比较简单，它里面没有 getText() 这个方法。
我们要获取按钮上的文字，必须告诉编译器：“我知道这个 Toggle 实际上就是一个 RadioButton，请把它当成 RadioButton 处理。”
这就是 (RadioButton) 的作用。
*/
          /*
控件	能用 getText()
Button	Label	RadioButton	CheckBox	ToggleButton	MenuItem

Text 节点（⚠️不是控件，但也有）
javafx.scene.text.Text

它也有：getText() setText()

Text t = new Text("Hello");
System.out.println(t.getText());
⚠️ 注意：
Text ≠ Label Text 是 图形节点，不是 UI 控件
                 */
/*
        rbRed.setOnAction(e -> {
            text.setFill(Color.RED);
        });

        rbYellow.setOnAction(e -> {
            text.setFill(Color.YELLOW);
        });

        rbBlack.setOnAction(e -> {
            text.setFill(Color.BLACK);
        });

        rbOrange.setOnAction(e -> {
            text.setFill(Color.ORANGE);
        });

        rbGreen.setOnAction(e -> {
            text.setFill(Color.GREEN);
        });

        每个按钮一个 setOnAction	“能用，但初级”
        共用 handler	“懂事件机制了”
        监听 ToggleGroup	“理解状态驱动”

 */
        //事实上，监听器和逐个处理的效果在这里相似

        HBox bottomBox = new HBox(10);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setStyle("-fx-padding: 10;");

        Button btnLeft = new Button("<--");
        Button btnRight = new Button ("-->");

        bottomBox.getChildren().addAll(btnLeft,btnRight);

        btnLeft.setOnAction(e->{
            text.setX(text.getX()-10);
        });
        btnRight.setOnAction(e->{
            text.setX(text.getX()+10);
        });

        BorderPane borderPane = new BorderPane();
        borderPane.setTop(topBox);
        borderPane.setCenter(textPane);
        borderPane.setBottom(bottomBox);

        Scene scene = new Scene(borderPane,450,200);
        primaryStage.setTitle("移动文本");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
