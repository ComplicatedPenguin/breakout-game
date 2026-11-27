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

    public static final int STATUSBAR_HEIGHT = 35;

    public static final int BALL_RADIUS = 8;
    public static final int BALL_GHOTR = BALL_RADIUS * 2;
    public static final double BALL_SPEED = 6.0;
    public static final double STARTING_ANGLE = 30.0;

    public static final double MAX_ANGLE = 60.0;
    public static final int STARTING_LIVES = 3;
}