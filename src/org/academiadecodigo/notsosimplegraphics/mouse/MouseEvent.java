package org.academiadecodigo.notsosimplegraphics.mouse;

public class MouseEvent {

    private double x;
    private double y;
    private final MouseEventType eventType;

    public MouseEvent(double x, double y, MouseEventType eventType) {
        this.x = x;
        this.y = y;
        this.eventType = eventType;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }

    public MouseEventType getEventType() {
        return eventType;
    }

    @Override
    public String toString() {
        return "MouseEvent[x=" + x + ",y=" + y + ",type=" + eventType + "]";
    }
}
