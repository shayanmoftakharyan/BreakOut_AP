package model;


public class Game {
    private int lives = Rules.LIVES;
    private boolean isGameover = false;
    private int score = 0;

    public void addScore(int points) {
        score += points;
    }

    public int getScore() {
        return score;
    }

    public void reset() {
        score = 0;
        lives = Rules.LIVES;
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
