public class Paddle {
    private double x;
    private final double y;

    public Paddle() {
        x = GameConstants.PADDLE_START_X;
        y = GameConstants.PADDLE_START_Y;
    }
    public void moveLeft() {
        x -= GameConstants.PADDLE_SPEED;;

        if (x < 0) {
            x = 0;
        }
    }
    public void moveRight() {
        x += GameConstants.PADDLE_SPEED;;

        if (x > GameConstants.WINDOW_WIDTH - GameConstants.PADDLE_WIDTH) {
            x = GameConstants.WINDOW_WIDTH - GameConstants.PADDLE_WIDTH;
        }
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public int getWidth() {
        return GameConstants.PADDLE_WIDTH;
    }
    public int getHeight() {
        return GameConstants.PADDLE_HEIGHT;
    }
}