package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import acm.graphics.GOval;
import model.Ball;

public class BallController extends KeyAdapter {
    private Ball ball;
    private GOval ballView;
    private double canvasWidth;
    private double topLimit;

    public BallController(Ball ball, GOval ballView,
                          double canvasWidth, double topLimit) {
        this.ball = ball;
        this.ballView = ballView;
        this.canvasWidth = canvasWidth;
        this.topLimit = topLimit;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            ball.launch();
        }
    }

    // One frame: move, bounce off walls, update the oval
    public void tick() {
        ball.move();
        double r = ball.getRadius();

        if (ball.getX() - r <= 0 && ball.getVx() < 0) {
            ball.reverseX();
        }
        if (ball.getX() + r >= canvasWidth && ball.getVx() > 0) {
            ball.reverseX();
        }
        if (ball.getY() - r <= topLimit && ball.getVy() < 0) {
            ball.reverseY();
        }

        ballView.setLocation(ball.getX() - r, ball.getY() - r);
    }
}