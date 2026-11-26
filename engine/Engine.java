package engine;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.Timer;

import config.Constants;
import model.Balls;
import model.Paddle;
import model.State;

public class Engine {
    private final Paddle paddle;
    private final JComponent canvas;
    private final Timer timer;

    private final Balls ball;

    private State state = State.READY;

    private boolean leftHeld;
    private boolean rightHeld;

    public Engine(Paddle paddle, JComponent canvas, Balls ball) {
        this.paddle = paddle;
        this.canvas = canvas;
        this.ball = ball;
        ball.landing(paddle);
        this.timer = new Timer(Constants.TICK, e -> tick());
        bindKeys();
    }

    public void start() {
        timer.start();
    }

    private void serve() {
        if (state == State.READY) {
            ball.launch();
            state = State.RUNNING;
        }
    }

    private void tick() {
        switch (state) {
            case READY -> {
                movePaddle();
                ball.landing(paddle);
            }
            case RUNNING -> {
                movePaddle();
                ball.move();
                ball.boingboing();
                if (ball.isBelowCanvas()) {
                    state = State.READY;
                    ball.landing(paddle);
                }
            }
            default -> { }
        }
        canvas.repaint();
    }
    private void bindPressed(String key, Runnable onPress) {
        InputMap inputs = canvas.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actions = canvas.getActionMap();

        inputs.put(KeyStroke.getKeyStroke("pressed " + key), key + "_pressed");
        actions.put(key + "_pressed", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { onPress.run(); }
        });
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
        bind("LEFT", () -> leftHeld = true, () -> leftHeld = false);
        bind("RIGHT", () -> rightHeld = true, () -> rightHeld = false);
        bindPressed("SPACE", this::serve);
    }

    private void bind(String key, Runnable onPress, Runnable onRelease) {
        InputMap inputs = canvas.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actions = canvas.getActionMap();

        inputs.put(KeyStroke.getKeyStroke("pressed " + key), key + "_pressed");
        inputs.put(KeyStroke.getKeyStroke("released " + key), key + "_released");

        actions.put(key + "_pressed", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { onPress.run(); }
        });
        actions.put(key + "_released", new AbstractAction() {
            @Override public void actionPerformed(ActionEvent e) { onRelease.run(); }
        });
    }
}