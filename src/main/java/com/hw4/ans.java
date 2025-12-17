package com.hw4;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Arc;
import javafx.scene.shape.ArcType;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class ans extends Application {

    @Override
    public void start(Stage stage) {
    GridPane grid = new GridPane();
    for (int row = 0; row < 2; row++) {
        for (int col = 0; col < 2; col++) {
            grid.add(createFan(), col, row);
        }
    }

    Scene scene = new Scene(grid, 400, 400);
    stage.setTitle("Fan");
    stage.setScene(scene);
    stage.show();
    }

    private Pane createFan() {
        Pane pane = new Pane();
        pane.setPrefSize(200, 200);
        double centerX = 100;
        double centerY = 100;
        double radius = 80;

        // 外圆
        Circle circle = new Circle(centerX, centerY, radius);
        circle.setFill(Color.WHITE);
        circle.setStroke(Color.BLACK);
        // 四个扇叶
        Arc leaf1 = createLeaf(centerX, centerY, 60, 60, 30);
        Arc leaf2 = createLeaf(centerX, centerY, 60, 60, 120);
        Arc leaf3 = createLeaf(centerX, centerY, 60, 60, 210);
        Arc leaf4 = createLeaf(centerX, centerY, 60, 60, 300);

        pane.getChildren().addAll(circle, leaf1, leaf2, leaf3, leaf4);
        return pane;
    }
    private Arc createLeaf(double cx, double cy,
                           double rx, double ry,double startAngle) {
        Arc arc = new Arc(cx, cy, rx, ry, startAngle, 35);
        arc.setFill(Color.BLACK);
        arc.setType(ArcType.ROUND);
        return arc;
    }
    public static void main(String[] args) {
        launch(args);
    }
}