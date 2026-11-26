package config;

public final class Constants {
    private Constants() {}

    public static final int CANVAS_WIDTH = 800;
    public static final int CANVAS_HEIGHT = 600;
    public static final int TICK = 16;

    public static final int PADDLE_WIDTH = 100;
    public static final int PADDLE_HEIGHT = 15;
    public static final int PADDLE_Y = 545;
    public static final int PADDLE_SPEED = 8;
    public static final int PADDLE_MIN_X = 0;
    public static final int PADDLE_MAX_X = CANVAS_WIDTH - PADDLE_WIDTH;
}