package com.hw1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Random;

public class poker extends Application {
    @Override
    public void start(Stage primaryStage) throws FileNotFoundException {
        /*
        ArrayList<Integer> nums = new ArrayList<>();
        Random r = new Random;
        while (nums.size()<3){
            int next = r.nextInt(52)+1;
            if (!nums.contains(n) ){
                nums.add(n);
            }
        }
         */
        HashSet<Integer> nums = new HashSet<>();
        Random r = new Random();
        while (nums.size() < 3) {
            nums.add(r.nextInt(52) + 1);
        }

        String basePath = "/image/card/";

        HBox root = new HBox(10);
        root.setPadding(new Insets(20));

        for (int n : nums) {
            String path = basePath + n + ".png";
/*
以前报错是因为 FileInputStream 去硬盘找 src/main/...，但路径不对。
现在能用是因为 getResourceAsStream("/image/...") 直接去编译好的包里找，那里肯定有。
 */
            java.io.InputStream stream = getClass().getResourceAsStream(path);
            if (stream == null){
                System.err.println("仍然找不到图片"+ path);
                continue;
            }

            ImageView img = new ImageView(new Image(stream));
            img.setFitWidth(120);//宽度设置为 120 像素
            img.setPreserveRatio(true);//保持纵横比
            root.getChildren().add(img);
        }

        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Poker");
        primaryStage.show();
/*
        1. 准备数据：创建一个包含1到52的列表
        ArrayList<Integer> cards = new ArrayList<>();
        for (int i = 1; i <= 52; i++) {
            cards.add(i);
        }
        // 2. 随机打乱

        Collections.shuffle(cards);

        // 3. 创建布局
        HBox pane = new HBox(15); // 卡片之间的间距为15
        pane.setPadding(new Insets(20));
        pane.setAlignment(Pos.CENTER);

        // 4. 绘制前三张牌（用矩形和文字代替图片）
        for (int i = 0; i < 3; i++) {
            pane.getChildren().add(createCard(cards.get(i)));
        }

        Scene scene = new Scene(pane, 400, 250); // 设置一下窗口大小
        primaryStage.setTitle("Exercise14_03 (No Images)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    // 辅助方法：绘制一张模拟的卡片
    private StackPane createCard(int cardNumber) {
        StackPane card = new StackPane();

        // 绘制卡片背景（白色矩形，黑色边框）
        Rectangle bg = new Rectangle(100, 150); // 宽100，高150
        bg.setFill(Color.WHITE);
        bg.setStroke(Color.BLACK);
        bg.setArcWidth(10); // 圆角
        bg.setArcHeight(10);

        // 绘制卡片上的数字
        Text text = new Text(String.valueOf(cardNumber));
        text.setFont(Font.font("Arial", 24)); // 设置字体大小

        // 将背景和文字堆叠在一起
        card.getChildren().addAll(bg, text);
        return card;
    }
*/
    }
    public static void main(String[] args) {
        launch(args);
    }
}