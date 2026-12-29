package model;

public class Ball {
    private double x, y;
    private double vx = 0;
    private double vy = 0;
    private final int radius = Rules.RADIUS;
    private boolean launched = false;

    public void setPosition(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public void launch() {
        if (launched) {
            return;          // ignore Space after the ball is already moving
        }
        launched = true;
        vx = 3;
        vy = -4;             // negative = upward
    }

    public void move() {
        x += vx;
        y += vy;
    }

    public void reverseX() {
        vx = -vx;
    }

    public void reverseY() {
        vy = -vy;
    }

    public void setVx(double vx) {
        this.vx = vx;
    }

    public void setVy(double vy) {
        this.vy = vy;
    }

    public void reset() {
        launched = false;
        vx = 0;
        vy = 0;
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

    public double getVx() {
        return vx;
    }

    public double getVy() {
        return vy;
    }

    public boolean isLaunched() {
        return launched;
    }

}
