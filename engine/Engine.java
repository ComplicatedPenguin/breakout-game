package engine;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.Timer;

import config.Constants;
import model.Balls;
import model.Paddle;
import model.State;
import view.BreakoutCanvas;;

public class Engine {
    private final Paddle paddle;
    private final BreakoutCanvas canvas;
    private int lives = Constants.STARTING_LIVES;
    private final Timer timer;

    private final Balls ball;

    private State state = State.READY;

    private boolean leftHeld;
    private boolean rightHeld;

    public Engine(Paddle paddle, BreakoutCanvas canvas, Balls ball) {
        this.paddle = paddle;
        this.canvas = canvas;
        this.ball = ball;
        ball.landing(paddle);
        this.timer = new Timer(Constants.TICK, e -> tick());
        bindKeys();
        canvas.setLives(lives);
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
                break;
            default:
                break;
        }
        canvas.repaint();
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
        }
    }
}