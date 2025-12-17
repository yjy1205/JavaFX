package com.diy;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class UI extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. 顶部：用户基本信息
        Label lblName = new Label("学员姓名:");
        TextField tfName = new TextField();
        tfName.setPromptText("请输入你的名字");



        RadioButton rbMale = new RadioButton("男");
        RadioButton rbFemale = new RadioButton("女");
/*
一个典型错误（新手常犯）

❌ 用 Button 表示选择：
Button btnMale = new Button("男");
Button btnFemale = new Button("女");
问题：
两个都能点，没有“当前选中是谁”

        ToggleGroup groupGender = new ToggleGroup();
        rbMale.setToggleGroup(groupGender);
        rbFemale.setToggleGroup(groupGender);
        rbMale.setSelected(true);
        */
        /*
        ToggleGroup 设置RadioButton的rbmale与rbFemale为同一个组，
        有我没他。选他我就没，选我就没他
         */
        HBox topBox = new HBox(10, lblName, tfName, new Label("| 性别:"), rbMale, rbFemale);
        topBox.setAlignment(Pos.CENTER_LEFT);
        topBox.setPadding(new Insets(10));
        topBox.setStyle("-fx-background-color: #f0f0f0; -fx-border-color: lightgrey;");

        // 2. 左侧：设置与选择
        VBox leftBox = new VBox(15);
        leftBox.setPadding(new Insets(10));
        leftBox.setPrefWidth(200);

        Label lblCourse = new Label("选择课程:");
        lblCourse.setFont(Font.font("Arial", 14));

        ComboBox<String> cboCourses = new ComboBox<>();
        cboCourses.getItems().addAll("有氧热身", "力量训练", "瑜伽放松");
        cboCourses.setPromptText("请选择...");
        cboCourses.setMaxWidth(Double.MAX_VALUE);

        CheckBox chkBgMusic = new CheckBox("开启背景音乐");
        chkBgMusic.setSelected(true);

        ListView<String> listViewLog = new ListView<>();
        listViewLog.setPrefHeight(150);

        TextArea taStatus = new TextArea();
        taStatus.setPrefHeight(100);
        taStatus.setEditable(false);
        taStatus.setText("系统就绪...\n等待选择课程...");

        leftBox.getChildren().addAll(lblCourse, cboCourses, chkBgMusic, new Label("训练记录:"), listViewLog, new Label("系统日志:"), taStatus);

        // 3. 中间：模拟屏幕 (用 StackPane + Rectangle 代替 MediaView)
        StackPane centerPane = new StackPane();
        centerPane.setStyle("-fx-background-color: black;");

        Rectangle screenPlaceholder = new Rectangle(400, 250, Color.DARKGRAY);
        Label lblScreenText = new Label("视频播放区\n(Media库未加载)");
        lblScreenText.setTextFill(Color.WHITE);

        // 绑定：让灰色方块随着窗口大小变化 (Binding 练习)
        screenPlaceholder.widthProperty().bind(centerPane.widthProperty().subtract(20));
        screenPlaceholder.heightProperty().bind(centerPane.heightProperty().subtract(20));

        /*
add(x)	+ x
subtract(x)	− x
multiply(x)	× x
divide(x)	÷ x
         */
        centerPane.getChildren().addAll(screenPlaceholder, lblScreenText);

        // 4. 底部：控制条
        HBox bottomBox = new HBox(15);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(15));

        Button btnPlay = new Button("播放");
        Button btnPause = new Button("暂停");
        Button btnStop = new Button("停止");

        Label lblVol = new Label("音量:");
        Slider slVolume = new Slider(0, 100, 50); // 0-100
        slVolume.setShowTickMarks(true);
        slVolume.setShowTickLabels(true);

        Label lblVolValue = new Label("50%");

        bottomBox.getChildren().addAll(btnPlay, btnPause, btnStop, new Separator(), lblVol, slVolume, lblVolValue);

        // ==========================================
        // 5. 【核心学习点】：Binding (绑定)
        // ==========================================

        // 只有当用户输入了名字 AND 选择了课程，播放按钮才可用
        btnPlay.disableProperty().bind(
                tfName.textProperty().isEmpty().or(cboCourses.valueProperty().isNull())
        );
        btnPause.disableProperty().bind(
                btnPlay.disableProperty()
        );

        // 这里的 Binding 稍微改一下，因为没有 mediaPlayer 了，我们只演示 UI 逻辑
        // 比如：背景方块的不透明度 绑定给 音量条 (假装有互动)
        screenPlaceholder.opacityProperty().bind(slVolume.valueProperty().divide(100));

        // ==========================================
        // 6. 【核心学习点】：Listener (监听器)
        // ==========================================

        // A. 监听 ComboBox
        cboCourses.getSelectionModel().selectedItemProperty().addListener((
                obs, oldVal, newVal) -> {
            if (newVal != null) {
                taStatus.appendText("已切换课程: " + newVal + "\n");
                listViewLog.getItems().add(tfName.getText() + " 选择了 " + newVal);
                lblScreenText.setText("正在播放:\n" + newVal);
            }
        });

        // B. 监听 Slider
        slVolume.valueProperty().addListener((obs,
                                              oldVal, newVal) -> {
            int percent = newVal.intValue();
            lblVolValue.setText(percent + "%");
            taStatus.appendText("音量调节: " + percent + "\n");
        });

        // C. 按钮事件
        btnPlay.setOnAction(e -> taStatus.appendText(">>> 播放开始\n"));
        btnPause.setOnAction(e -> taStatus.appendText("|| 暂停\n"));
        btnStop.setOnAction(e -> {
            taStatus.appendText("[] 停止\n");
            lblScreenText.setText("已停止");
        });

        // 7. 布局
        BorderPane root = new BorderPane();
        root.setTop(topBox);
        root.setLeft(leftBox);
        root.setCenter(centerPane);
        root.setBottom(bottomBox);

        Scene scene = new Scene(root, 800, 500);
        primaryStage.setTitle("JavaFX 练习 (无Media版)");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}