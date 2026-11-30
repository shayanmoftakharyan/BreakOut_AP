package model;

import java.io.*;

public class HighScoreStorage {

    private static final String FILE_NAME = "highscore.txt";

    public static int loadHighScore() {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME));
            String line = reader.readLine();
            reader.close();

            return Integer.parseInt(line);

        } catch (Exception e) {
            return 0; // No high score file yet
        }
    }

    public static void saveHighScore(int score) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME));
            writer.write(String.valueOf(score));
            writer.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}