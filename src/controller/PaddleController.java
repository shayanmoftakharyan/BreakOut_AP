package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import acm.graphics.GOval;
import acm.graphics.GRect;
import model.Ball;
import model.Paddle;

public class PaddleController extends KeyAdapter {
    private Paddle paddle;
    private GRect paddleView;
    private Ball ball;
    private GOval ballView;

    public PaddleController(Paddle paddle, GRect paddleView,
                            Ball ball, GOval ballView) {
        this.paddle = paddle;
        this.paddleView = paddleView;
        this.ball = ball;
        this.ballView = ballView;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
        paddleView.setLocation(paddle.getX(), paddle.getY());
        if(!ball.isLaunched()) {
            placeBallOnPaddle();
        }
    }

    private void placeBallOnPaddle() {
        double r = ball.getRadius();
        ball.setPosition(paddle.getX() + paddle.getWidth() / 2,
                         paddle.getY() - r);
        ballView.setLocation(ball.getX() - r, ball.getY() - r);
    }
}