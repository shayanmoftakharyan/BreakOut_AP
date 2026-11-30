package model;

public class Ball {
    private double x, y;
    private double dx = 60;
    private double dy = 60;
    private final int radius = 16;

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void move() {
        x += dx;
        y += dy;
    }

    public int getRadius() {
        return radius;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

}
