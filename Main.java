import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import engine.Engine;
import model.Balls;
import model.Paddle;
import view.BreakoutCanvas;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Paddle paddle = new Paddle();
                Balls ball = new Balls();

                BreakoutCanvas canvas = new BreakoutCanvas(paddle, ball);
                Engine engine = new Engine(paddle, canvas, ball);

                JFrame frame = new JFrame("Breakout");
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setResizable(false);
                frame.add(canvas);
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);

                engine.start();
            }
        });
    }
}