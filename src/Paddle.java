public class Paddle {
    private double x;
    private final double y;
    private static final int WIDTH = 100;
    private static final int HEIGHT = 15;
    private static final int SPEED = 8;

    public Paddle() {
        x = 350;
        y = 545;
    }
    public void moveLeft() {
        x -= SPEED;

        if (x < 0) {
            x = 0;
        }
    }
    public void moveRight() {
        x += SPEED;

        if (x > 700) {
            x = 700;
        }
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public int getWidth() {
        return WIDTH;
    }
    public int getHeight() {
        return HEIGHT;
    }
}