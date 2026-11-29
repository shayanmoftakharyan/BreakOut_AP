package model;

public class Brick {
    private int dx;
    private int dy;
    private boolean status; //exploded or not

    public boolean getstatus() {
        return status;
    }

    public void hit() {
        this.status = false;
    }

    
}
