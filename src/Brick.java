import javax.print.DocFlavor;

public class Brick {
    private double x;
    private double y;
    private static final int WIDTH = 85;
    private static final int HEIGHT = 25;
    private static final int SCORE = 100;
    private boolean destroyed;

    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        destroyed = false;
    }
    public int hit() {
        if (!destroyed) {
            destroyed = true;
            return SCORE;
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
        return WIDTH;
    }
    public int getHeight() {
        return HEIGHT;
    }
}
