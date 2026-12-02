package view;

import model.Balls;
import model.Paddle;

import javax.swing.JPanel;

import config.Constants;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Toolkit;

import model.Brick;
import model.Grid;
import java.util.List;

import model.State;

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

    private Grid bricks;
    private int score;
    private int highScore;

    private State state = State.READY;


    public void setState(State state) {
        this.state = state;
    }

    private static final Color[] ROW_COLORS = {
        new Color(0x4F82E0),
        new Color(0xCC4040),
        new Color(0xEBC440),
        new Color(0x2E8B47),
        new Color(0xE8893A)
    };

    private static final int CURRENT_SCORE_Y = 25;
    private static final int HIGH_SCORE_RIGHT_SPACING = 15;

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

        if (bricks != null) {
            List<Brick> list = bricks.getBricks();
            for (int i = 0; i < list.size(); i++) {
                Brick brick = list.get(i);
                if (!brick.isHealthy()) {
                    continue;
                }
                int row = i / Constants.BRICK_COLS;
                g.setColor(ROW_COLORS[row]);
                g.fillRoundRect(brick.getX(), brick.getY(),
                        brick.getWidth(), brick.getHeight(),
                        0, 0);
            }
        }

        g.setColor(Color.WHITE);
        String scoreText = String.format("%05d", score);
        int scoreWidth = g.getFontMetrics().stringWidth(scoreText);
        int scoreX = (Constants.CANVAS_WIDTH - scoreWidth) / 2;
        g.drawString(scoreText, scoreX, CURRENT_SCORE_Y);

        String highText = "HI " + String.format("%05d", highScore);;
        int highWidth = g.getFontMetrics().stringWidth(highText);
        int highX = Constants.CANVAS_WIDTH - highWidth - HIGH_SCORE_RIGHT_SPACING;
        g.drawString(highText, highX, CURRENT_SCORE_Y);

        if (state == State.PAUSED) {
            drawMessage(g, "PAUSED - press P", 300);
        } else if (state == State.GAME_OVER) {
            drawMessage(g, "GAME OVER - press R", 300);
        } else if (state == State.VICTORY) {
            drawMessage(g, "YOU WIN - press R", 300);
        }
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public void setBricks(Grid bricks) {
        this.bricks = bricks;
    }
    public void setScore(int score) {
        this.score = score;
    }
    public void setHighScore(int highScore) {
        this.highScore = highScore;
    }

    private void drawMessage(Graphics g, String text, int y) {
        g.setColor(Color.WHITE);
        int width = g.getFontMetrics().stringWidth(text);
        int x = (Constants.CANVAS_WIDTH - width) / 2;
        g.drawString(text, x, y);
    }
}