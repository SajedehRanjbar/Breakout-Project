public class Ball {
    private double x;
    private double y;
    private double vx;
    private double vy;
    public Ball(double x, double y) {
        this.x = x;
        this.y = y;
        vx = 0;
        vy = 0;
    }
    public void move() {
        x += vx;
        y += vy;
    }
    public void launch() {
        vx = 0;
        vy = -GameConstants.BALL_BASE_SPEED;
    }
    public void reverseX() {
        vx = -vx;
    }
    public void reverseY() {
        vy = -vy;
    }
    public double getX() {
        return x;
    }
    public double getY() {
        return y;
    }
    public double getVx() {
        return vx;
    }
    public double getVy() {
        return vy;
    }
    public int getDiameter() {
        return GameConstants.BALL_DIAMETER;
    }
    public double getRadius() {
        return GameConstants.BALL_DIAMETER / 2.0;
    }
    public void setX(double x) {
        this.x = x;
    }
    public void setY(double y) {
        this.y = y;
    }
    public void setVx(double vx) {
        this.vx = vx;
    }
    public void setVy(double vy) {
        this.vy = vy;
    }
    public void bounceFromPaddle(Paddle paddle) {
        double paddleCenter = paddle.getX() + paddle.getWidth() / 2.0;
        double ballCenter = x + GameConstants.BALL_DIAMETER / 2.0;
        double offset = (ballCenter - paddleCenter) / (paddle.getWidth() / 2.0);

        if (offset < -1) {
            offset = -1;
        }
        if (offset > 1) {
            offset = 1;
        }
        double angle = offset * Math.toRadians(GameConstants.PADDLE_MAX_BOUNCE_ANGLE);
        double speed = Math.sqrt(vx * vx + vy * vy);
        vx = speed * Math.sin(angle);
        vy = -Math.abs(speed * Math.cos(angle));
    }
}