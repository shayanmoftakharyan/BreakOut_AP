package model;


public class Game {
    private int lives = 3;
    private boolean isGameover = false;

    public void reset() {
        lives = 3;
        isGameover = false;
    }

    public void lose() {
        lives -= 1;
        if (lives == 0) {
            isGameover = true;
        }
    }

    public int getLives() {
        return lives;
    }

    public boolean isGameover() {
        return isGameover;
    }
}
