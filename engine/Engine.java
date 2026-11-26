package engine;

import config.Constants;
import model.Paddle;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.awt.event.ActionEvent;

public class Engine {
    private final Paddle paddle;
    private final JComponent canvas;
    private final Timer timer;

    private boolean leftHeld;
    private boolean rightHeld;

    public Engine(Paddle paddle, JComponent canvas) {
        this.paddle = paddle;
        this.canvas = canvas;
        this.timer = new Timer(Constants.TICK, e -> tick());
        bindKeys();
    }

    public void start() {
        timer.start();
    }

    private void tick() {
        if (leftHeld) {
            paddle.moveLeft();
        }
        if (rightHeld) {
            paddle.moveRight();
        }
        canvas.repaint();
    }

    private void bindKeys() {
        bind("LEFT", () -> leftHeld = true, () -> leftHeld = false);
        bind("RIGHT", () -> rightHeld = true, () -> rightHeld = false);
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