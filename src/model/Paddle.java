package model;

public class Paddle {
    private double x = 350 ;
    private final double dx = 8;
    private final double y = 545;
    private final double width = 100;
    private final double height = 15;



    public void moveLeft() {
        if (x - dx > 0) {
            x -= dx;
        }
    }

    public void moveRight() {
        if (x + dx < 700) {
            x += dx;
        }
    }

    public void reset() {
        x = 350;
    }
    
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getDx() {
        return dx;
    }

}
