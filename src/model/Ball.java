package model;

public class Ball {
    private double x, y, dx, dy;
    private final int radius;

    public void move() {
        x += dx;
        y += dy;
    }

    public double getx() {
        return x;
    }

    public double gety() {
        return y;
    }

}
