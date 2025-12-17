package com.hw8;

import com.hw4.FourFans;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Slider;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import javafx.util.Duration;

public class 风扇转动 extends Application{
    @Override
    public void start(Stage primaryStage) {
        FanPane fanPane = new FanPane();
        Button btPause = new Button("Pause");
        Button btResume = new Button("Resume");
        Button btReverse = new Button("Reverse");

        HBox hBox = new HBox(5);
        hBox.setAlignment(Pos.CENTER);
        hBox.getChildren().addAll(btPause,btResume,btReverse);

        Slider slider = new Slider();
        slider.setMax(5);
        slider.setMin(0);
        slider.setValue(1);

        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(fanPane);
        borderPane.setTop(hBox);
        borderPane.setBottom(slider);

        btPause.setOnAction(e-> fanPane.pause());
        btResume.setOnAction(e->fanPane.play());
        btReverse.setOnAction(e-> fanPane.reverse());

        fanPane.rateProperty().bind(slider.valueProperty());

        Scene scene = new Scene(borderPane,400,400);
        primaryStage.setTitle("风扇转动");
        primaryStage.setScene(scene);
        primaryStage.show();
        fanPane.play();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
class FanPane extends Pane{
    private Circle circle = new Circle();
    private Arc[] arcs = new Arc[4];
    private double startAngle = 30;
    private Timeline animation;
    private double increment = 5;

    public FanPane(){
        circle.setStroke(Color.BLACK);//填充图形边框颜色
        circle.setFill(Color.WHITE);//填充图形内颜色

        circle.centerXProperty().bind(widthProperty().divide(2));
        circle.centerYProperty().bind(heightProperty().divide(2));
        circle.radiusProperty().bind(
                javafx.beans.binding.Bindings.min(widthProperty(),heightProperty())
                        .divide(2).multiply(0.9)
        );
//绑定的Pane的宽和高 且受到小的那个制约     注意这个FanPane继承Pane
        //heightProperty() 就是 this.heightProperty()
        getChildren().add(circle);

        for (int i = 0;i<4;i++){
            arcs[i] = new Arc();
            arcs[i].setFill(Color.BLACK);
            arcs[i].setType(ArcType.ROUND);
            arcs[i].setLength(35);

            arcs[i].centerXProperty().bind(circle.centerXProperty());
            arcs[i].centerYProperty().bind(circle.centerYProperty());
            arcs[i].radiusXProperty().bind(circle.radiusProperty().multiply(0.9));
            arcs[i].radiusYProperty().bind(circle.radiusProperty().multiply(0.9));
//永远是0.9倍，从绑定的那一刻起
            getChildren().add(arcs[i]);
        }
        updateBladeAngles();

        animation = new Timeline(
                new KeyFrame(Duration.millis(20),e->move())
        );
        animation.setCycleCount(Timeline.INDEFINITE);//无限循环
    }
    private void move(){
        startAngle += increment;
        updateBladeAngles();
    }
    private void updateBladeAngles(){
        for (int i = 0; i < 4; i++) {
            arcs[i].setStartAngle(startAngle+i*90);
        }
    }

    public void play(){
        animation.play();
    }
    public void pause(){
        animation.pause();
    }
    public void reverse(){
        increment = -increment;
    }

    public javafx.beans.property.DoubleProperty rateProperty(){
        return animation.rateProperty();
    }
}