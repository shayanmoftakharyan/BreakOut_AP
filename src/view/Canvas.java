package view;

import acm.graphics.GLine;
import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import controller.PaddleController;
import java.util.ArrayList;
import model.Brick;
import model.Paddle;

public class Canvas extends GraphicsProgram {

    private static final int WINDOW_WIDTH = 816;
    private static final int WINDOW_HEIGHT = 662;

    @Override 
    public void init() {
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    @Override 
    public  void run() {

        //NavBar
        GLine line = new GLine(0, 35, getWidth(), 35);
        add(line);

        //Paddle
        createPaddle();

        //Bricks
        createBricks();

    }

    public void createPaddle() {
        Paddle paddle = new Paddle();

        GRect paddleView = new GRect(paddle.getX(), paddle.getY(),
                                     paddle.getWidth(), paddle.getHeight());
        paddleView.setFilled(true);
        addKeyListeners(new PaddleController(paddle, paddleView));

        add(paddleView);
    }

    public void createBricks() {
        ArrayList<Brick> brickList = new ArrayList<>();
        ArrayList<GRect> brickListView = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                Brick brick = new Brick(i, j);
                GRect brickView = new GRect(brick.getX(), brick.getY(),
                brick.getWidth(), brick.getHeight());
                brickView.setFilled(true);
                add(brickView);
                brickList.add(brick);
                brickListView.add(brickView);
            }
        }
    }
}
