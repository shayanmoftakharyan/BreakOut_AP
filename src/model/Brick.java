package model;

public class Brick {
    private final double width = 85;
    private final double height = 25;
    private int r, c;
    private double x, y;
    private boolean disrupted;

    //Constructore
    public Brick(int row, int column) {
        this.r = row;
        this.c = column;
        x = 39 + (c * 91);
        y = 60 + (r * 31);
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

    public boolean getDisrupted() {
        return disrupted;
    }

    public void hit() {
        this.disrupted = true;
    }



}
