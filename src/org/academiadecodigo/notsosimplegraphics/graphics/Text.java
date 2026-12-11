package org.academiadecodigo.notsosimplegraphics.graphics;

import javax.swing.JLabel;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;

/**
 * Texto desenhado no ecrã, com o mesmo comportamento da biblioteca original.
 */
public class Text implements Shape, Colorable, Movable {

    private Color color = Color.BLACK;
    private final JLabel label = new JLabel();
    private double x;
    private double y;
    private double xGrow;
    private double yGrow;

    public Text(double x, double y, String message, fonts font, int size) {
        this.x = x;
        this.y = y;
        label.setText(message);
        label.setFont(new Font(font.fontName, Font.BOLD, size));
    }

    @Override
    public int getX() {
        return (int) Math.round(x - xGrow);
    }

    @Override
    public int getY() {
        return (int) Math.round(y - yGrow);
    }

    @Override
    public int getWidth() {
        return (int) Math.round(label.getPreferredSize().getWidth() + 2 * xGrow);
    }

    @Override
    public int getHeight() {
        return (int) Math.round(label.getPreferredSize().getHeight() + 2 * yGrow);
    }

    @Override
    public void translate(double dx, double dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void grow(double dx, double dy) {
        xGrow += dx;
        yGrow += dy;
    }

    @Override
    public void setColor(Color color) {
        this.color = color;
    }

    @Override
    public Color getColor() {
        return color;
    }

    public void setText(String message) {
        label.setText(message);
    }

    @Override
    public void draw() {
        Canvas.getInstance().show(this);
    }

    @Override
    public void delete() {
        Canvas.getInstance().hide(this);
    }

    @Override
    public String toString() {
        return "Text[x=" + getX() + ",y=" + getY() + ",message=" + label.getText() + "]";
    }

    @Override
    public void paintShape(Graphics2D g) {
        if (color == null) {
            return;
        }
        label.setForeground(new java.awt.Color(color.getRed(), color.getGreen(), color.getBlue()));
        Dimension size = label.getPreferredSize();
        if (size.width > 0 && size.height > 0) {
            label.setBounds(0, 0, size.width, size.height);
            g.translate(getX(), getY());
            label.paint(g);
        }
    }
}
