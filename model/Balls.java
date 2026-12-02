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
        x = paddle.getX() + paddle.getWidth() / 2.0 - Constants.BALLS_RADIUS;
        y = paddle.getY() - Constants.BALLS_GHOTR;
        velocity_x = 0;
        velocity_y = 0;
    }

    public void launch() {
        double angle = Math.toRadians(Constants.STARTING_ANGLE);
        velocity_x = Constants.BALLS_SPEED * Math.sin(angle);
        velocity_y = -Constants.BALLS_SPEED * Math.cos(angle);
    }

    public void move() {
        x += velocity_x;
        y += velocity_y;
    }

    public void boingboing() {
        if (x < 0) {
            x = 0;
            reverseX();
        } else if (x + Constants.BALLS_GHOTR > Constants.CANVAS_WIDTH) {
            x = Constants.CANVAS_WIDTH - Constants.BALLS_GHOTR;
            reverseX();
        }
        if (y < Constants.STATUSBAR_HEIGHT) {
            y = Constants.STATUSBAR_HEIGHT;
            reverseY();
        }
    }

    public void reverseX() { velocity_x = -velocity_x; }
    public void reverseY() { velocity_y = -velocity_y; }

    public boolean hellZone() {
        return (y + Constants.BALLS_GHOTR) > Constants.CANVAS_HEIGHT;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public int getRadius() { return Constants.BALLS_RADIUS; }

    public boolean hits(Paddle paddle) {
        if (velocity_y <= 0) {
            return false;
        }

        double ballLeft = x;
        double ballRight = x + Constants.BALLS_GHOTR;
        double ballTop = y;
        double ballBottom = y + Constants.BALLS_GHOTR;

        double paddleLeft = paddle.getX();
        double paddleRight = paddle.getX() + paddle.getWidth();
        double paddleTop = paddle.getY();
        double paddleBottom = paddle.getY() + paddle.getHeight();

        if (ballRight <= paddleLeft) {
            return false;
        }
        if (ballLeft >= paddleRight) {
            return false;
        }

        if (ballBottom <= paddleTop) {
            return false;
        }
        if (ballTop >= paddleBottom) {
            return false;
        }

        return true;
    }
    public void bounceOffPaddle(Paddle paddle) {
        double halfWidth = paddle.getWidth() / 2.0;
        double paddleCenter = paddle.getX() + halfWidth;
        double ballCenter = x + Constants.BALLS_RADIUS;
        double deltaX = ballCenter - paddleCenter;

        double offset = deltaX / halfWidth;
        if (offset < -1.0) {
            offset = -1.0;
        }
        if (offset > 1.0) {
            offset = 1.0;
        }

        double maxAngle = Math.toRadians(Constants.MAX_ANGLE);
        double angle = offset * maxAngle;

        double speed = Math.hypot(velocity_x, velocity_y);

        double newVx = speed * Math.sin(angle);
        double newVy = speed * Math.cos(angle);
        velocity_x = newVx;
        velocity_y = -newVy;

        y = paddle.getY() - Constants.BALLS_GHOTR;
    }
    public boolean bounceOffBrick(Brick brick){
        double balls_left=x;
        double balls_right=x+Constants.BALLS_GHOTR;
        
        double balls_top = y;
        double balls_bottom = y + Constants.BALLS_GHOTR;

        double brick_left = brick.getX();
        double brick_right = brick.getX() + Constants.BALLS_GHOTR;
        double brick_top = brick.getY();
        double brick_bottom = brick.getY() + Constants.BALLS_GHOTR;

        if (balls_right <= brick_left || balls_left >= brick_right || balls_bottom <= brick_top || balls_top >= brick_bottom){
            return false;
        }

        double sinkX = Math.min(balls_right, brick_right) - Math.max(balls_left, brick_left);
        double sinkY = Math.min(balls_bottom, brick_bottom) - Math.max(balls_top, brick_top);
        if (sinkY < sinkX){
            reverseY();
        } else{
            reverseX();
        }
        return true;
    }
}