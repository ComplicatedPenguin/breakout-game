package engine;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Timer;

import config.Constants;
import model.Balls;
import model.Paddle;
import model.State;
import view.BreakoutCanvas;

import data.HighScoreStorage;
import model.Brick;
import model.Grid;

public class Engine {
    private final Paddle paddle;
    private final BreakoutCanvas canvas;
    private int lives = Constants.STARTING_LIVES;
    private final Timer timer;

    private final Balls ball;

    private State state = State.READY;

    private boolean leftHeld;
    private boolean rightHeld;

    private final Grid bricks;
    private final HighScoreStorage storage;
    private int score = 0;

    public Engine(Paddle paddle, BreakoutCanvas canvas, Balls ball, Grid bricks, HighScoreStorage storage) {
        this.paddle = paddle;
        this.canvas = canvas;
        this.ball = ball;
        ball.landing(paddle);
        this.timer = new Timer(Constants.TICK, e -> tick());
        bindKeys();
        canvas.setLives(lives);

        this.bricks = bricks;
        this.storage = storage;
        canvas.setScore(score);
        canvas.setHighScore(storage.loadHighScore());
    }

    public void start() {
        timer.start();
        canvas.requestFocusInWindow();
    }

    private void serve() {
        if (state == State.READY) {
            ball.launch();
            state = State.RUNNING;
        }
    }

    private void tick() {
        switch (state) {
            case READY:
                movePaddle();
                ball.landing(paddle);
                break;
            case RUNNING:
                movePaddle();
                ball.move();
                ball.boingboing();
                if (ball.hits(paddle)) {
                    ball.bounceOffPaddle(paddle);
                }
                if (ball.hellZone()) {
                    loseLife();
                }
                hitsChecker();
                break;
            default:
                break;
        }
        canvas.setState(state);
        canvas.repaint();
    }

    private void Pause() {
        if (state == State.RUNNING) {
            state = State.PAUSED;
        } else if (state == State.PAUSED) {
            state = State.RUNNING;
        }
    }

    private void Restart() {
        lives = Constants.STARTING_LIVES;
        score = 0;
        bricks.reset();
        paddle.restart();
        ball.landing(paddle);
        state = State.READY;

        canvas.setLives(lives);
        canvas.setScore(score);
    }
    private void hitsChecker() {
        for (Brick brick : bricks.getBricks()) {
            if (!brick.isHealthy()) {
                continue;
            }
            if (ball.bounceOffBrick(brick)) {
                score += brick.hit();
                canvas.setScore(score);
                break;
            }
        }

        if (bricks.allCrushed()) {
            state = State.VICTORY;
            saveHighScore();
        }
    }

    private void saveHighScore() {
        storage.saveHighScore(score);
        canvas.setHighScore(storage.loadHighScore());
    }

    private void movePaddle() {
        if (leftHeld) {
            paddle.moveLeft();
        }
        if (rightHeld) {
            paddle.moveRight();
        }
    }

    private void bindKeys() {
        canvas.setFocusable(true);
        canvas.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        leftHeld = true;
                        break;
                    case KeyEvent.VK_RIGHT:
                        rightHeld = true;
                        break;
                    case KeyEvent.VK_SPACE:
                        serve();
                        break;
                    case KeyEvent.VK_P:
                        Pause();
                        break;
                    case KeyEvent.VK_R:
                        Restart();
                        break;
                    default:
                        break;
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_LEFT:
                        leftHeld = false;
                        break;
                    case KeyEvent.VK_RIGHT:
                        rightHeld = false;
                        break;
                    default:
                        break;
                }
            }
        });
    }
    private void loseLife() {
        lives-=1;
        canvas.setLives(lives);
        if (lives > 0) {
            state = State.READY;
            ball.landing(paddle);
        } else {
            state = State.GAME_OVER;
            saveHighScore();
        }
    }
}