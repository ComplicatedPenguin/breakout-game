import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import engine.Engine;
import model.Paddle;
import view.BreakoutCanvas;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Paddle paddle = new Paddle();
            BreakoutCanvas canvas = new BreakoutCanvas(paddle);
            Engine engine = new Engine(paddle, canvas);

            JFrame frame = new JFrame("Breakout");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(canvas);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            engine.start();
        });
    }
}