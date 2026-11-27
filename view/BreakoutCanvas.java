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

    public static final Color BALL_COLOR = new Color(0x2E8B47);
    private final Balls ball;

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
        g.fillOval((int) Math.round(ball.getX()), (int) Math.round(ball.getY()), Constants.BALL_GHOTR, Constants.BALL_GHOTR);
    }
}