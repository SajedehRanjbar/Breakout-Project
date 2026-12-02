import acm.program.GraphicsProgram;
import java.awt.event.KeyEvent;

public class Main extends GraphicsProgram {
    private Paddle paddle;
    private BreakoutCanvas canvas;

    public void run() {
        setSize(800, 600);
        paddle = new Paddle();
        canvas = new BreakoutCanvas(this);
        canvas.drawPaddle(paddle);
        addKeyListeners();
    }
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            paddle.moveLeft();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            paddle.moveRight();
        }
        canvas.drawPaddle(paddle);
    }
}