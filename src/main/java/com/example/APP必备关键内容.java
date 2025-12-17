package com.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;



public class APP必备关键内容 extends Application {
    @Override
    public void start(Stage primaryStage){
        Label nameLabel = new Label("用户名：");
        TextField nameInput = new TextField();

        Label passLabel = new Label("密码：");
        TextField passInput = new TextField();

        Button loginBtn = new Button("登录");
        Button cancelBtn = new Button("取消");

        loginBtn.setOnAction(e->{
            String username = nameInput.getText();
            System.out.println("你点击了登录按钮！");
            System.out.println("输入的用户名是："+username);

            if (username.equals("admin")){
                System.out.println("登陆成功");
            }else{
                System.out.println("用户不存在");
                loginBtn.setStyle("-fx-background-color:red");
            }
        });

        VBox row1 = new VBox(10);
        row1.getChildren().addAll(nameLabel,nameInput);
        row1.setAlignment(Pos.CENTER);

        VBox row2 = new VBox(10);
        row2.getChildren().addAll(passLabel,passInput);
        row2.setAlignment(Pos.CENTER);

        VBox row3 = new VBox(10);
        row3.getChildren().setAll(loginBtn,cancelBtn);
        row3.setAlignment(Pos.CENTER);

        HBox root = new HBox(15);
        root.getChildren().addAll(row1,row2,row3);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root,400,300);
        primaryStage.setTitle("登录布局练习");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
