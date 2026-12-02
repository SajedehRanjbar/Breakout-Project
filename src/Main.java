import acm.program.GraphicsProgram;
import java.awt.event.KeyEvent;

public class Main extends GraphicsProgram {
    private GameEngine gameEngine;

    public void run() {
        setSize(GameConstants.WINDOW_WIDTH, GameConstants.WINDOW_HEIGHT);
        setBackground(java.awt.Color.BLACK);
        Paddle paddle = new Paddle();
        BrickManager brickManager = new BrickManager();
        Ball ball = new Ball(paddle.getX() + GameConstants.BALL_START_X_OFFSET, paddle.getY() - GameConstants.BALL_START_Y_OFFSET);
        BreakoutCanvas canvas = new BreakoutCanvas(this);
        canvas.drawPaddle(paddle);
        canvas.drawBricks(brickManager);
        canvas.drawBall(ball);
        HighScoreStorage scoreStorage = new InMemoryScoreStorage();
        gameEngine = new GameEngine(paddle, ball, canvas, brickManager, scoreStorage);
        addKeyListeners();
        new Thread(() -> gameEngine.start()).start();

        pause(GameConstants.STARTUP_FOCUS_DELAY);
        getGCanvas().requestFocusInWindow();
    }
    public void keyPressed(KeyEvent e) {
        gameEngine.keyPressed(e.getKeyCode());
    }
    public void keyReleased(KeyEvent e) {
        gameEngine.keyReleased(e.getKeyCode());
    }
}