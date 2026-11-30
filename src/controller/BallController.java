package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import acm.graphics.GOval;
import acm.graphics.GRect;
import java.util.ArrayList;

import model.Ball;
import model.Brick;
import model.Paddle;
import model.Game;

public class BallController extends KeyAdapter {
    private Ball ball;
    private Paddle paddle;
    private Game game;
    private GOval ballView;
    private GRect paddleView;
    private double canvasWidth;
    private double canvasHeight;
    private double topLimit;
    private ArrayList<Brick> bricks;
    private ArrayList<GRect> brickViews;

    public BallController(Ball ball, Paddle paddle, Game game, GOval ballView, GRect paddleView,
                        ArrayList<Brick> bricks, ArrayList<GRect> brickViews,
                        double canvasWidth, double canvasHeight, double topLimit) {
        this.ball = ball;
        this.paddle = paddle;
        this.game = game;
        this.ballView = ballView;
        this.paddleView = paddleView;
        this.canvasWidth = canvasWidth;
        this.canvasHeight = canvasHeight;
        this.topLimit = topLimit;
        this.bricks = bricks;
        this.brickViews = brickViews;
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

    //bouncd of bricks
    private void checkBrickCollision() {
        double r = ball.getRadius();
        double ballLeft = ball.getX() - r;
        double ballRight = ball.getX() + r;
        double ballTop = ball.getY() - r;
        double ballBottom = ball.getY() + r;

        for (int k = 0; k < bricks.size(); k++) {
            Brick brick = bricks.get(k);
            if (brick.getDisrupted()) {
                continue;                       // already destroyed
            }

            double brickRight = brick.getX() + brick.getWidth();
            double brickBottom = brick.getY() + brick.getHeight();

            double overlapX = Math.min(ballRight, brickRight) - Math.max(ballLeft, brick.getX());
            double overlapY = Math.min(ballBottom, brickBottom) - Math.max(ballTop, brick.getY());

            if (overlapX > 0 && overlapY > 0) {
                // Reverse the axis with the smaller overlap (handles corners too)
                if (overlapX < overlapY) {
                    ball.reverseX();
                } else {
                    ball.reverseY();
                }
                brick.hit();
                brickViews.get(k).setVisible(false);
                game.addScore(100);
                break;                          // one brick per tick
            }
        }
    }

    //reset
    public void placeBallOnPaddle() {
        double r = ball.getRadius();
        ball.setPosition(paddle.getX() + paddle.getWidth() / 2,
            paddle.getY() - r);
        ballView.setLocation(ball.getX() - r, ball.getY() - r);
    }

    private void resetRound() {
        paddle.reset();
        ball.reset();
        paddleView.setLocation(paddle.getX(), paddle.getY());  // this line was missing
        placeBallOnPaddle();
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

        checkBrickCollision();

        boolean overlapsX = ball.getX() + r >= paddle.getX()
                 && ball.getX() - r <= paddle.getX() + paddle.getWidth();
        boolean overlapsY = ball.getY() + r >= paddle.getY()
                 && ball.getY() - r <= paddle.getY() + paddle.getHeight();

        if (ball.getVy() > 0 && overlapsX && overlapsY) {
            bounceOffPaddle();
        }

        //Bounceoff the bottom line
        if (ball.getY() - r > canvasHeight) {
            game.lose();
            resetRound();
        }

    }
}