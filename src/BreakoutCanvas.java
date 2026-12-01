import acm.graphics.GRect;
import acm.program.GraphicsProgram;
public class BreakoutCanvas {
    private GraphicsProgram program;
    private GRect paddleShape;

    public BreakoutCanvas(GraphicsProgram program) {
        this.program = program;
    }
    public void drawPaddle(Paddle paddle) {
        if (paddleShape == null) {
            paddleShape = new GRect(
                    paddle.getX(),
                    paddle.getY(),
                    paddle.getWidth(),
                    paddle.getHeight()
            );

            paddleShape.setFilled(true);
            program.add(paddleShape);
        } else {
            paddleShape.setLocation(paddle.getX(), paddle.getY());
        }
    }
}
