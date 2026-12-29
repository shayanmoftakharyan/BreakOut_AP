package model;

public class Brick {
    private final double width = Rules.BRICK_W;
    private final double height = Rules.BRICK_H;
    private int r, c;
    private double x, y;
    private boolean disrupted;

    // Row and column are zero-based.
    public Brick(int row, int column) {
        this.r = row;
        this.c = column;
        x = Rules.LEFT + c * (width + Rules.GAP);
        y = Rules.TOP + r * (height + Rules.GAP);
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
