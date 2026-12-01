import acm.program.GraphicsProgram;
public class Main extends GraphicsProgram {
    public void run(){
        setSize(800,600);
        Paddle paddle = new Paddle();
        BreakoutCanvas canvas = new BreakoutCanvas(this);
        canvas.drawPaddle(paddle);

    }
}