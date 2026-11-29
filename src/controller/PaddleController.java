package controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import acm.graphics.GRect;
import model.Paddle;

public class PaddleController extends KeyAdapter {
    private Paddle paddle;
    private GRect paddleView;

    public PaddleController(Paddle paddle, GRect paddleView) {
        this.paddle = paddle;
        this.paddleView = paddleView;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
        paddleView.setLocation(paddle.getX(), paddle.getY());
    }
}
