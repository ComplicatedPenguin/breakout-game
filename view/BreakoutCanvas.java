package view;

import model.Balls;
import model.Paddle;

import javax.swing.JPanel;

import config.Constants;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;

public class BreakoutCanvas extends JPanel {
    private static final Color BACKGROUND_COLOR = new Color(0x1E1B24);
    private static final Color PADDLE_COLOR = Color.WHITE;
    private final Paddle paddle;

    public static final Color BALL_COLOR = Color.ORANGE;
    private final Balls ball;

    private int lives;
    private static final int HEART_START_X = 15;
    private static final int HEART_SPACING = 30;
    private static final int HEART_SIZE = 15;
    private static final int HEART_Y = (Constants.STATUSBAR_HEIGHT - HEART_SIZE)/2 ;


    private static final Color STATUSBAR_BACKGROUND = new Color(0x2B2733);

    public BreakoutCanvas(Paddle paddle, Balls ball) {
        this.paddle = paddle;
        setPreferredSize(new Dimension(Constants.CANVAS_WIDTH, Constants.CANVAS_HEIGHT));
        setBackground(BACKGROUND_COLOR);
        this.ball = ball;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(PADDLE_COLOR);
        g.fillRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());

        // this has sth to do with telling the underlying windowing server on linux(X11 or Wayland) to draw everything it was given. It really helped with smoothness at least on my device with sway(wayland)
        Toolkit.getDefaultToolkit().sync();

        g.setColor(BALL_COLOR);
        g.fillOval((int) Math.round(ball.getX()), (int) Math.round(ball.getY()), Constants.BALLS_GHOTR, Constants.BALLS_GHOTR);
        g.setColor(STATUSBAR_BACKGROUND);
        g.fillRect(0, 0, Constants.CANVAS_WIDTH, Constants.STATUSBAR_HEIGHT);
        g.setColor(Color.RED);
        for (int i = 0; i < Constants.STARTING_LIVES; i++) {
            int life_x = HEART_START_X + i * HEART_SPACING;
            if (i < lives) {
                g.fillOval(life_x, HEART_Y, HEART_SIZE, HEART_SIZE);
            } else {
                g.drawOval(life_x, HEART_Y, HEART_SIZE, HEART_SIZE);
            }
        }
    }

    public void setLives(int lives) {
        this.lives = lives;
    }
}