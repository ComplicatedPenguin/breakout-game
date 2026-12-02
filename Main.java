import javax.swing.JFrame;
import javax.swing.SwingUtilities;

import engine.Engine;
import model.Balls;
import model.Paddle;
import view.BreakoutCanvas;

import data.HighScoreStorage;
import data.InMemoryScoreStorage;
import model.Grid;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Paddle paddle = new Paddle();
                Balls ball = new Balls();
                Grid bricks = new Grid();
                HighScoreStorage storage = new InMemoryScoreStorage();

                BreakoutCanvas canvas = new BreakoutCanvas(paddle, ball);
                Engine engine = new Engine(paddle, canvas, ball, bricks, storage);
                canvas.setBricks(bricks);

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