package model;
import config.Constants;

public class Brick {
    private final int x;
    private final int y;

    private boolean healthy;

    public Brick(int row, int column){
        int iX = Constants.BRICK_WIDTH + Constants.BRICK_GAP;
        int jY = Constants.BRICK_HEIGHT + Constants.BRICK_GAP;
        x = Constants.BRICK_C + column * iX;
        y = Constants.BRICK_R + row * jY;
        healthy = true;
    }
    public int hit() {
        healthy = false;
        return Constants.BRICK_POINTS;
    }

    public boolean isHealthy() {
        return healthy;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getWidth() {
        return Constants.BRICK_WIDTH;
    }
    public int getHeight() {
        return Constants.BRICK_HEIGHT;
    }
}
