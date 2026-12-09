/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.javafxscore;

/**
 *
 * @author user
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class JavaFXScore extends Application {

    @Override
    public void start(Stage primaryStage) {
        // 1. 建立隐形網格表格（GridPane）
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        // 2. 建立輸入框、按鈕與顯示結果標籤
        Label lblChinese = new Label("國文：");
        TextField txtChinese = new TextField();

        Label lblEnglish = new Label("英文：");
        TextField txtEnglish = new TextField();

        Label lblMath = new Label("數學：");
        TextField txtMath = new TextField();

        Button btnCalc = new Button("計算");
        Label lblResult = new Label("請輸入三科成績後按計算");

        // 3. 用 (欄, 列) 放進 GridPane（第 0 欄放文字，第 1 欄放輸入框）
        grid.add(lblChinese, 0, 0);
        grid.add(txtChinese, 1, 0);
        grid.add(lblEnglish, 0, 1);
        grid.add(txtEnglish, 1, 1);
        grid.add(lblMath, 0, 2);
        grid.add(txtMath, 1, 2);
        grid.add(btnCalc, 1, 3);
        grid.add(lblResult, 0, 4, 2, 1);

        // 4. 建立計算類別物件，按按鈕時呼叫它算分
        Score scoreCalc = new Score();

        btnCalc.setOnAction(e -> {
            try {
                int c = Integer.parseInt(txtChinese.getText().trim());
                int eng = Integer.parseInt(txtEnglish.getText().trim());
                int m = Integer.parseInt(txtMath.getText().trim());

                scoreCalc.setScores(c, eng, m);
                double avg = scoreCalc.getAverage();
                String grade = scoreCalc.getGrade();

                lblResult.setText("平均 " + avg + "，等第 " + grade);
            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入數字！");
            }
        });

        Scene scene = new Scene(grid, 320, 220);
        var css = getClass().getResource("/com/mycompany/javafxscore/style.css");
if (css != null) scene.getStylesheets().add(css.toExternalForm());
        primaryStage.setTitle("成績等第計算器");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
Application.launch(JavaFXScore.class, args);
    }
}
