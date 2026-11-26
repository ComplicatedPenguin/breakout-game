package model;

import config.Constants;

public class Balls {
    private double x;
    private double y;
    private double velocity_x;
    private double velocity_y;

    public Balls() {
        velocity_x = 0;
        velocity_y = 0;
    }

    public void landing(Paddle paddle) {
        x = paddle.getX() + paddle.getWidth() / 2.0 - Constants.BALL_RADIUS;
        y = paddle.getY() - Constants.BALL_GHOTR;
        velocity_x = 0;
        velocity_y = 0;
    }

    public void launch() {
        double angle = Math.toRadians(Constants.STARTING_ANGLE);
        velocity_x = Constants.BALL_SPEED * Math.sin(angle);
        velocity_y = -Constants.BALL_SPEED * Math.cos(angle);
    }

    public void move() {
        x += velocity_x;
        y += velocity_y;
    }

    public void boingboing() {
        if (x < 0) {
            x = 0;
            reverseX();
        } else if (x + Constants.BALL_GHOTR > Constants.CANVAS_WIDTH) {
            x = Constants.CANVAS_WIDTH - Constants.BALL_GHOTR;
            reverseX();
        }
        if (y < Constants.STATUSBAR_HEIGHT) {
            y = Constants.STATUSBAR_HEIGHT;
            reverseY();
        }
    }

    public void reverseX() { velocity_x = -velocity_x; }
    public void reverseY() { velocity_y = -velocity_y; }

    public boolean isBelowCanvas() {
        return (y + Constants.BALL_GHOTR) > Constants.CANVAS_HEIGHT;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getRadius() { return Constants.BALL_RADIUS; }
}