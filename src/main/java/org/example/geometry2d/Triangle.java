package org.example.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Triangle extends Shape {

    public Triangle(double x, double y, double size, Color color) {
        super(x, y, size, color);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        // Вершины треугольника
        double[] xPoints = {
                x,                          // верхняя
                x - size,                   // левая нижняя
                x + size                    // правая нижняя
        };
        double[] yPoints = {
                y - size,                   // верхняя
                y + size * 0.866,           // левая нижняя (sqrt(3)/2)
                y + size * 0.866            // правая нижняя
        };
        gc.fillPolygon(xPoints, yPoints, 3);
    }

    @Override
    public boolean contains(double px, double py) {
        // Упрощённая проверка: точка внутри описанной окружности
        double dx = px - x;
        double dy = py - y;
        return Math.sqrt(dx * dx + dy * dy) <= size;
    }
}