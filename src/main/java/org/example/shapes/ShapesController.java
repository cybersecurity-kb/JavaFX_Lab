package org.example.shapes;

import org.example.geometry2d.Circle;
import org.example.geometry2d.Rectangle;
import org.example.geometry2d.Shape;
import org.example.geometry2d.Triangle;
import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class ShapesController {

    @FXML
    private Canvas canvas;

    private final List<Shape> shapes = new ArrayList<>();
    private Shape draggedShape = null;
    private double dragOffsetX = 0;
    private double dragOffsetY = 0;

    @FXML
    public void initialize() {
        // Обработчики мыши на Canvas
        canvas.setOnMousePressed(this::handleMousePressed);
        canvas.setOnMouseDragged(this::handleMouseDragged);
        canvas.setOnMouseReleased(this::handleMouseReleased);

        // Первичная отрисовка
        redraw();
    }

    @FXML
    private void handleAddCircle() {
        double x = Math.random() * (canvas.getWidth() - 100) + 50;
        double y = Math.random() * (canvas.getHeight() - 100) + 50;
        double radius = Math.random() * 30 + 20; // 20-50
        Color color = randomColor();
        shapes.add(new Circle(x, y, radius, color));
        redraw();
    }

    @FXML
    private void handleAddRectangle() {
        double x = Math.random() * (canvas.getWidth() - 100) + 50;
        double y = Math.random() * (canvas.getHeight() - 100) + 50;
        double size = Math.random() * 30 + 20;
        Color color = randomColor();
        shapes.add(new Rectangle(x, y, size, color));
        redraw();
    }

    @FXML
    private void handleAddTriangle() {
        double x = Math.random() * (canvas.getWidth() - 100) + 50;
        double y = Math.random() * (canvas.getHeight() - 100) + 50;
        double size = Math.random() * 30 + 20;
        Color color = randomColor();
        shapes.add(new Triangle(x, y, size, color));
        redraw();
    }

    @FXML
    private void handleClear() {
        shapes.clear();
        redraw();
    }

    private void handleMousePressed(MouseEvent event) {
        double x = event.getX();
        double y = event.getY();

        if (event.isSecondaryButtonDown()) {
            // Правая кнопка: смена цвета
            for (int i = shapes.size() - 1; i >= 0; i--) {
                Shape shape = shapes.get(i);
                if (shape.contains(x, y)) {
                    shape.randomizeColor();
                    redraw();
                    return;
                }
            }
        } else if (event.isPrimaryButtonDown()) {
            // Левая кнопка: захват фигуры (сверху вниз — первая найденная)
            for (int i = shapes.size() - 1; i >= 0; i--) {
                Shape shape = shapes.get(i);
                if (shape.contains(x, y)) {
                    draggedShape = shape;
                    dragOffsetX = x - shape.getX();
                    dragOffsetY = y - shape.getY();

                    // Перемещаем фигуру в конец списка (на первый план)
                    shapes.remove(i);
                    shapes.add(shape);
                    redraw();
                    return;
                }
            }
        }
    }

    private void handleMouseDragged(MouseEvent event) {
        if (draggedShape != null) {
            double newX = event.getX() - dragOffsetX;
            double newY = event.getY() - dragOffsetY;
            draggedShape.moveTo(newX, newY);
            redraw();
        }
    }

    private void handleMouseReleased(MouseEvent event) {
        draggedShape = null;
    }

    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        for (Shape shape : shapes) {
            shape.draw(gc);
        }
    }

    private Color randomColor() {
        return Color.color(Math.random(), Math.random(), Math.random());
    }
}