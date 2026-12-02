import acm.program.GraphicsProgram;
import java.awt.event.KeyEvent;

public class Main extends GraphicsProgram {
    private GameEngine gameEngine;

    public void run() {
        setSize(800, 600);
        setBackground(java.awt.Color.BLACK);
        Paddle paddle = new Paddle();
        BrickManager brickManager = new BrickManager();
        Ball ball = new Ball(paddle.getX() + 42, paddle.getY() - 16);
        BreakoutCanvas canvas = new BreakoutCanvas(this);
        canvas.drawPaddle(paddle);
        canvas.drawBricks(brickManager);
        canvas.drawBall(ball);
        HighScoreStorage scoreStorage = new InMemoryScoreStorage();
        gameEngine = new GameEngine(paddle, ball, canvas, brickManager, scoreStorage);
        addKeyListeners();
        new Thread(() -> gameEngine.start()).start();

        pause(100);
        getGCanvas().requestFocusInWindow();
    }
    public void keyPressed(KeyEvent e) {
        gameEngine.keyPressed(e.getKeyCode());
    }
    public void keyReleased(KeyEvent e) {
        gameEngine.keyReleased(e.getKeyCode());
    }
}