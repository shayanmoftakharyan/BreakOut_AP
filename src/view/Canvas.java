package view;

import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import controller.PaddleController;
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

        Paddle paddle = new Paddle();

        GRect paddleView = new GRect(paddle.getX(), paddle.getY(),
                                     paddle.getWidth(), paddle.getHeight());
        paddleView.setFilled(true);
        addKeyListeners(new PaddleController(paddle, paddleView));
        
        add(paddleView);
    }
}
