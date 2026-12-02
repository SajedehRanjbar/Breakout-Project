public class GameEngine {
    private Paddle paddle;
    private BreakoutCanvas canvas;
    private Boolean movingLeft;
    private Boolean movingRight;

    public GameEngine(Paddle paddle, BreakoutCanvas canvas) {
        this.paddle = paddle;
        this.canvas = canvas;
    }
    public void keyPressed(int keyCode){

    }
}
