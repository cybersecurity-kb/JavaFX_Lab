package org.example.calculator;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;

public class CalculatorController {

    @FXML
    private TextField display;

    private String currentInput = "0";
    private double previousValue = 0;
    private String currentOperator = null;
    private boolean isNewNumber = true;
    private boolean hasError = false;

    @FXML
    public void initialize() {
        display.setText("0");
        // Обработчик клавиатуры
        display.setOnKeyPressed(this::handleKeyPress);
    }

    private void handleKeyPress(KeyEvent event) {
        String key = event.getText();

        if (key.matches("[0-9]")) {
            handleDigitInput(key);
        } else if (key.equals(".")) {
            handleDot();
        } else if (key.equals("+") || key.equals("-") || key.equals("*") || key.equals("/")) {
            handleOperatorInput(key);
        } else if (key.equals("Enter") || key.equals("=")) {
            handleEquals();
        } else if (key.equals("Escape")) {
            handleClear();
        } else if (key.equals("Backspace")) {
            handleBackspace();
        }
        // Игнорируем остальные клавиши
    }

    @FXML
    private void handleDigit(ActionEvent event) {
        javafx.scene.control.Button btn = (javafx.scene.control.Button) event.getSource();
        handleDigitInput(btn.getText());
    }

    private void handleDigitInput(String digit) {
        if (hasError) {
            handleClear();
        }

        if (isNewNumber) {
            currentInput = digit;
            isNewNumber = false;
        } else {
            // Ограничение длины
            if (currentInput.length() < 15) {
                currentInput += digit;
            }
        }
        display.setText(currentInput);
    }

    @FXML
    private void handleDot() {
        if (hasError) {
            handleClear();
        }

        if (isNewNumber) {
            currentInput = "0.";
            isNewNumber = false;
        } else if (!currentInput.contains(".")) {
            currentInput += ".";
        }
        display.setText(currentInput);
    }

    @FXML
    private void handleOperator(ActionEvent event) {
        javafx.scene.control.Button btn = (javafx.scene.control.Button) event.getSource();
        handleOperatorInput(btn.getText());
    }

    private void handleOperatorInput(String operator) {
        if (hasError) return;

        // Если уже есть оператор и пользователь ввёл новое число — вычисляем промежуточный результат
        if (currentOperator != null && !isNewNumber) {
            handleEquals();
        }

        previousValue = Double.parseDouble(currentInput);
        currentOperator = operator;
        isNewNumber = true;
    }

    @FXML
    private void handleEquals() {
        if (hasError || currentOperator == null) return;

        double currentValue = Double.parseDouble(currentInput);
        double result = 0;

        switch (currentOperator) {
            case "+" -> result = previousValue + currentValue;
            case "-" -> result = previousValue - currentValue;
            case "*" -> result = previousValue * currentValue;
            case "/" -> {
                if (currentValue == 0) {
                    display.setText("Ошибка: деление на 0");
                    hasError = true;
                    currentInput = "0";
                    currentOperator = null;
                    return;
                }
                result = previousValue / currentValue;
            }
        }

        // Форматирование результата (убираем лишние нули)
        currentInput = formatResult(result);
        display.setText(currentInput);
        previousValue = result;
        currentOperator = null;
        isNewNumber = true;
    }

    @FXML
    private void handleClear() {
        currentInput = "0";
        previousValue = 0;
        currentOperator = null;
        isNewNumber = true;
        hasError = false;
        display.setText("0");
    }

    private void handleBackspace() {
        if (hasError || currentInput.length() <= 1) {
            handleClear();
        } else {
            currentInput = currentInput.substring(0, currentInput.length() - 1);
            display.setText(currentInput);
        }
    }

    private String formatResult(double value) {
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}