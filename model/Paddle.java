package model;

import config.Constants;

public class Paddle {
    private int x;
    private final int y = Constants.PADDLE_Y;

    public Paddle() {
        restart();
    }


    public void moveLeft() {
        x = Math.max(Constants.PADDLE_MIN_X, x - Constants.PADDLE_SPEED);
    }

    public void moveRight() {
        x = Math.min(Constants.PADDLE_MAX_X, x + Constants.PADDLE_SPEED);
    }


    public void restart() {
        x = (Constants.CANVAS_WIDTH - Constants.PADDLE_WIDTH) / 2;
    }

    public int getX(){ 
        return x;
    }
    public int getY(){
        return y;
    }
    public int getWidth(){
        return Constants.PADDLE_WIDTH;
    }
    public int getHeight(){
        return Constants.PADDLE_HEIGHT;
    }
}