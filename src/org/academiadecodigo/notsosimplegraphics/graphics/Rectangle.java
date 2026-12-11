package org.academiadecodigo.notsosimplegraphics.graphics;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

/**
 * Retângulo desenhado no ecrã, com o mesmo comportamento da biblioteca original.
 */
public class Rectangle implements Shape, Colorable, Fillable, Movable {

    private Color color = Color.BLACK;
    private boolean filled = false;
    private double x;
    private double y;
    private double width;
    private double height;

    public Rectangle() {
    }

    public Rectangle(double x, double y, double width, double height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    @Override
    public int getX() {
        return (int) Math.round(x);
    }

    @Override
    public int getY() {
        return (int) Math.round(y);
    }

    @Override
    public int getWidth() {
        return (int) Math.round(width);
    }

    @Override
    public int getHeight() {
        return (int) Math.round(height);
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    public void setDimentions(double width, double height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void grow(double dx, double dy) {
        width += 2 * dx;
        height += 2 * dy;
        x -= dx;
        y -= dy;
    }

    @Override
    public Color getColor() {
        return color;
    }

    @Override
    public void setColor(Color color) {
        this.color = color;
    }

    @Override
    public void draw() {
        filled = false;
        Canvas.getInstance().show(this);
    }

    @Override
    public void delete() {
        Canvas.getInstance().hide(this);
    }

    @Override
    public void fill() {
        filled = true;
        Canvas.getInstance().show(this);
    }

    @Override
    public boolean isFilled() {
        return filled;
    }

    @Override
    public void paintShape(Graphics2D g) {
        Rectangle2D.Double rect = new Rectangle2D.Double(getX(), getY(), getWidth(), getHeight());
        g.setColor(new java.awt.Color(color.getRed(), color.getGreen(), color.getBlue()));
        if (filled) {
            g.fill(rect);
        } else {
            g.draw(rect);
        }
    }

    @Override
    public String toString() {
        return "Rectangle[x=" + getX() + ",y=" + getY() + ",width=" + getWidth() + ",height=" + getHeight() + "]";
    }
}
