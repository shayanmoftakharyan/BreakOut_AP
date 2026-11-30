package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import acm.graphics.GOval;
import model.Ball;
import model.Paddle;

public class BallController extends KeyAdapter {
    private Ball ball;
    private Paddle paddle;
    private GOval ballView;
    private double canvasWidth;
    private double topLimit;

    public BallController(Ball ball, Paddle paddle, GOval ballView,
                          double canvasWidth, double topLimit) {
        this.ball = ball;
        this.paddle = paddle;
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

    //bounce of paddle
    private void bounceOffPaddle() {
        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
        double ballCenter = ball.getX();
        double deltaX = ballCenter - paddleCenter;
        double halfWidth = paddle.getWidth() / 2.0;

        double offset = deltaX / halfWidth;
        offset = Math.max(-1.0, Math.min(1.0, offset));

        double angle = offset * Math.toRadians(60.0);
        double speed = Math.hypot(ball.getVx(), ball.getVy());

        ball.setVx(speed * Math.sin(angle));
        ball.setVy(-Math.abs(speed * Math.cos(angle)));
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

        boolean overlapsX = ball.getX() + r >= paddle.getX()
                 && ball.getX() - r <= paddle.getX() + paddle.getWidth();
        boolean overlapsY = ball.getY() + r >= paddle.getY()
                 && ball.getY() - r <= paddle.getY() + paddle.getHeight();

        if (ball.getVy() > 0 && overlapsX && overlapsY) {
            bounceOffPaddle();
        }

    }
}