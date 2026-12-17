package org.example.geometry2d;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public abstract class Shape {

    protected double x;
    protected double y;
    protected double size;
    protected Color color;

    public Shape(double x, double y, double size, Color color) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.color = color;
    }

    public abstract void draw(GraphicsContext gc);

    public abstract boolean contains(double px, double py);

    public void moveTo(double newX, double newY) {
        this.x = newX;
        this.y = newY;
    }

    public void randomizeColor() {
        this.color = Color.color(Math.random(), Math.random(), Math.random());
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getSize() { return size; }
    public Color getColor() { return color; }

    public void setColor(Color color) { this.color = color; }
}