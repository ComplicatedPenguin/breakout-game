package model;


import java.util.ArrayList;
import java.util.List;

import config.Constants;

public class Grid {
    private final List<Brick> bricks = new ArrayList<>();

    public Grid() {
        reset();
    }

    public boolean allCrushed() {
        for (Brick brick : bricks) {
            if (brick.isHealthy()) {
                return false;
            }
        }
        return true;
    }

    public void reset() {
        bricks.clear();
        for (int row = 0; row < Constants.BRICK_ROWS; row++) {
            for (int col = 0; col < Constants.BRICK_COLS; col++) {
                bricks.add(new Brick(row, col));
            }
        }
    }

    public List<Brick> getBricks() {
        return bricks;
    }
}
