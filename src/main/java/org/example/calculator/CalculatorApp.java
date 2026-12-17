package org.example.calculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class CalculatorApp extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {
        // Загружаем разметку
        FXMLLoader loader = new FXMLLoader(getClass().getResource("calculator.fxml"));
        Parent root = loader.load();

        // Создаём сцену и окно
        Scene scene = new Scene(root, 400, 500);
        primaryStage.setTitle("Калькулятор");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(300);  // Минимальный размер окна
        primaryStage.setMinHeight(400);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}