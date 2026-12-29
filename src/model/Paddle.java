package model;

public class Paddle {
    private double x = (Rules.WIDTH - Rules.PAD_WIDTH) / 2.0;
    private final double dx = Rules.STEP;
    private final double y = Rules.PAD_Y;
    private double width = Rules.PAD_WIDTH;
    private final double height = Rules.PAD_HEIGHT;


    public void moveLeft() {
        x = Math.max(0, x - dx);
    }

    public void moveRight() {
       x = Math.min(Rules.WIDTH - width, x + dx);
    }

    public void reset() {
        width = Rules.PAD_WIDTH;
        x = (Rules.WIDTH - width) / 2;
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
