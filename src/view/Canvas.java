package view;

import acm.graphics.GLabel;
import acm.graphics.GLine;
import acm.graphics.GOval;
import acm.graphics.GRect;
import acm.program.GraphicsProgram;
import controller.PaddleController;

import java.security.PrivateKey;
import java.util.ArrayList;

import model.Ball;
import model.Brick;
import model.Paddle;
import model.Game;
import controller.BallController;

public class Canvas extends GraphicsProgram {

    private static final int WINDOW_WIDTH = 816;
    private static final int WINDOW_HEIGHT = 662;

    // Fields: every method of Canvas can use them
    private Paddle paddle;
    private GRect paddleView;
    private Ball ball;
    private GOval ballView;
    private GLabel livesLabel;
    private GLabel ScoreLabel;
    private Game game = new Game();
    private ArrayList<Brick> brickList = new ArrayList<>();
    private ArrayList<GRect> brickListView = new ArrayList<>();

    @Override 
    public void init() {
        setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    @Override 
    public void run() {

        //NavBar
        GLine line = new GLine(0, 35, getWidth(), 35);
        add(line);

        //Paddle
        createPaddle();

        //Ball
        createBall();

        //Bricks
        createBricks();

        addKeyListeners(new PaddleController(paddle, paddleView, ball, ballView));
        BallController ballController =
        new BallController(ball, paddle, game, ballView, paddleView, brickList, brickListView,
                        getWidth(), getHeight(), 35);

        addKeyListeners(ballController);

        livesLabel = new GLabel("Lives: " + game.getLives(), 39, 25);
        livesLabel.setFont("SansSerif-18");
        add(livesLabel);

        ScoreLabel = new GLabel("Scores: " + game.getScore(), 600, 25);
        ScoreLabel.setFont("SansSerif-18");
        add(ScoreLabel);

        while (!game.isGameover()) {
            if (ball.isLaunched()) {
                ballController.tick();
            }
            livesLabel.setLabel("Lives: " + game.getLives());
            ScoreLabel.setLabel("Scores: " + game.getScore());
            pause(16);
        }

        GLabel over = new GLabel("Game Over");
        over.setFont("SansSerif-36");
        add(over, (getWidth() - over.getWidth()) / 2, getHeight() / 2);
    }

    public void createPaddle() {
        paddle = new Paddle();

        paddleView = new GRect(paddle.getX(), paddle.getY(),
                                     paddle.getWidth(), paddle.getHeight());
        paddleView.setFilled(true);

        add(paddleView);
    }

    public void createBall() {
        ball = new Ball();

        ball.setPosition(paddle.getX() + paddle.getWidth() / 2,
                 paddle.getY() - ball.getRadius());
        
        double r = ball.getRadius();
        ballView = new GOval(ball.getX() - r, ball.getY() - r, 2 * r, 2 * r);

        ballView.setFilled(true);
        add(ballView);
    }

    public void createBricks() {
        brickList = new ArrayList<>();
        brickListView = new ArrayList<>();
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
