package org.academiadecodigo.notsosimplegraphics.graphics;

import java.awt.Graphics2D;

public interface Shape {
    int getX();
    int getY();
    int getWidth();
    int getHeight();
    void draw();
    void delete();
    void grow(double dx, double dy);
    void paintShape(Graphics2D g);
}
