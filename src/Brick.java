public class Brick {
    private double x;
    private double y;
    private boolean destroyed;

    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        destroyed = false;
    }
    public int hit() {
        if (!destroyed) {
            destroyed = true;
            return GameConstants.BRICK_SCORE;
        }
        return 0;
    }
    public boolean isDestroyed() {
        return destroyed;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public int getWidth() {
        return GameConstants.BRICK_WIDTH;
    }
    public int getHeight() {
        return GameConstants.BRICK_HEIGHT;
    }
}
