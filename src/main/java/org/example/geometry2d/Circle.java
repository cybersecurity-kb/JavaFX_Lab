package org.example.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Circle extends Shape {

    public Circle(double x, double y, double radius, Color color) {
        super(x, y, radius, color);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillOval(x - size, y - size, size * 2, size * 2);
    }

    @Override
    public boolean contains(double px, double py) {
        // Расстояние от точки до центра <= радиус
        double dx = px - x;
        double dy = py - y;
        return Math.sqrt(dx * dx + dy * dy) <= size;
    }
}