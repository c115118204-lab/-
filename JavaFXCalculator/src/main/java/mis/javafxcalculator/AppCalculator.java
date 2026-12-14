package mis.javafxcalculator;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;

public class AppCalculator extends Application {

    @Override
    public void start(Stage stage) {

        GridPane root = new GridPane();
        root.setAlignment(Pos.CENTER);
        Label titleLabel = new Label("簡易計算機");
        titleLabel.setId("titleLabel");

        HBox header = new HBox(titleLabel);
        header.setId("header");
        header.setMaxWidth(Double.MAX_VALUE);
        header.setAlignment(Pos.CENTER);

        TextField txtNum1 = new TextField();
        TextField txtNum2 = new TextField();
        txtNum1.getStyleClass().add("text-field");
        txtNum2.getStyleClass().add("text-field");
        Label lblNum1 = new Label("第一個數字：");
        Label lblNum2 = new Label("第二個數字：");
        Calculator calculator = new Calculator();

        Button btnAdd = new Button("+");
        Button btnSubtract = new Button("-");
        Button btnMultiply = new Button("×");
        Button btnDivide = new Button("÷");

        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(20);
        buttonGrid.setVgap(10);
        buttonGrid.setAlignment(Pos.CENTER);

        buttonGrid.add(btnAdd, 0, 0);
        buttonGrid.add(btnSubtract, 1, 0);
        buttonGrid.add(btnMultiply, 0, 1);
        buttonGrid.add(btnDivide, 1, 1);

        btnAdd.getStyleClass().add("calc-button");
        btnSubtract.getStyleClass().add("calc-button");
        btnMultiply.getStyleClass().add("calc-button");
        btnDivide.getStyleClass().add("calc-button");

        Label lblResult = new Label("計算結果：");
        lblResult.setId("resultLabel");
        System.out.println(lblResult.getId());

        root.setHgap(10);
        root.setVgap(10);

        root.add(header, 0, 0, 2, 1);
        GridPane.setFillWidth(header, true);

        root.add(lblNum1, 0, 1);
        root.add(txtNum1, 1, 1);

        root.add(lblNum2, 0, 2);
        root.add(txtNum2, 1, 2);

        root.add(buttonGrid, 0, 3, 2, 2);

        root.add(lblResult, 0, 5, 2, 1);

        btnAdd.setOnAction(e -> {
            try {
                double a = Double.parseDouble(txtNum1.getText());
                double b = Double.parseDouble(txtNum2.getText());

                calculator.setNumbers(a, b);

                double result = calculator.add();

                lblResult.setText("計算結果：" + result);

            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入有效的數字！");
            }
        });

        btnSubtract.setOnAction(e -> {
            try {
                double a = Double.parseDouble(txtNum1.getText());
                double b = Double.parseDouble(txtNum2.getText());

                calculator.setNumbers(a, b);

                double result = calculator.subtract();

                lblResult.setText("計算結果：" + result);

            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入有效的數字！");
            }
        });

        btnMultiply.setOnAction(e -> {
            try {
                double a = Double.parseDouble(txtNum1.getText());
                double b = Double.parseDouble(txtNum2.getText());

                calculator.setNumbers(a, b);

                double result = calculator.multiply();

                lblResult.setText("計算結果：" + result);

            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入有效的數字！");
            }
        });

        btnDivide.setOnAction(e -> {
            try {
                double a = Double.parseDouble(txtNum1.getText());
                double b = Double.parseDouble(txtNum2.getText());

                calculator.setNumbers(a, b);

                double result = calculator.divide();

                lblResult.setText("計算結果：" + result);

            } catch (NumberFormatException ex) {
                lblResult.setText("請輸入有效的數字！");
            } catch (ArithmeticException ex) {
                lblResult.setText("不能除以 0！");
            }
        });

        Scene scene = new Scene(root, 450, 400);

        scene.getStylesheets().add(
                getClass().getResource("/style4.css").toExternalForm()
        );

        stage.setTitle("簡易計算機");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
