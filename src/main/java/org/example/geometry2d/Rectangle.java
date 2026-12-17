package org.example.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Rectangle extends Shape {

    public Rectangle(double x, double y, double size, Color color) {
        super(x, y, size, color);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(color);
        gc.fillRect(x - size, y - size, size * 2, size * 2);
    }

    @Override
    public boolean contains(double px, double py) {
        // Точка внутри квадрата: |px - x| <= size && |py - y| <= size
        return Math.abs(px - x) <= size && Math.abs(py - y) <= size;
    }
}