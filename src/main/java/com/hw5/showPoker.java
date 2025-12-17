package com.hw5;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.Random;
import java.util.List;

public class showPoker extends Application{
    private static final int CARD_COUNT = 4;
    private final ImageView[] cardsViews = new ImageView[CARD_COUNT];
    private final Random random = new Random();

    @Override
    public void start(Stage primaryStage){
        HBox cardBox = new HBox(10);
        cardBox.setAlignment(Pos.CENTER);
        cardBox.setPadding(new Insets(10));

        for (int i = 0; i < CARD_COUNT; i++){
            cardsViews[i] = new ImageView();
            cardsViews[i].setFitWidth(70);
            cardsViews[i].setFitHeight(100);
            cardsViews[i].setPreserveRatio(true);
            cardBox.getChildren().add(cardsViews[i]);
        }

        Button refreshButton = new Button("Refresh");
        refreshButton.setPrefSize(80,20);
        refreshButton.setOnAction(e->drawCards());
        BorderPane.setAlignment(refreshButton,Pos.CENTER);
        BorderPane.setMargin(refreshButton,new Insets(10));
/*
    Padding 是内边距（让肚子里的东西别贴皮）。
    Margin 是外边距（让我别贴着邻居或墙壁）。
     */
        BorderPane root = new BorderPane();
        root.setCenter(cardBox);
        root.setBottom(refreshButton);

        Scene scene = new Scene(root,350,200);
        primaryStage.setTitle("showPoker");
        primaryStage.setScene(scene);
        primaryStage.show();

        drawCards();
    }

    private void drawCards(){
        List<Integer> nums = new ArrayList<>();

        while (nums.size() < CARD_COUNT){
            int a = random.nextInt(54)+1;
            if (!nums.contains(a)){
                nums.add(a);
            }
        }

        for (int i = 0; i < CARD_COUNT; i++) {
            int n = nums.get(i);
            String path = "/image/card/"+n+".png";
            Image img = new Image(path);
            cardsViews[i].setImage(img);
        }
    }


    public static void main(String[] args) {
        launch(args);
    }
}
