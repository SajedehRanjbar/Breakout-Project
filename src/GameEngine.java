public class GameEngine {
    private Paddle paddle;
    private Ball ball;
    private BreakoutCanvas canvas;
    private BrickManager brickManager;
    private volatile boolean movingLeft;
    private volatile boolean movingRight;
    private int score = 0;
    private int lives = GameConstants.STARTING_LIVES;
    private int highScore;
    private GameState gameState = GameState.READY;
    private HighScoreStorage scoreStorage;

    public GameEngine(Paddle paddle, Ball ball, BreakoutCanvas canvas, BrickManager brickManager, HighScoreStorage scoreStorage) {
        this.paddle = paddle;
        this.ball = ball;
        this.canvas = canvas;
        this.brickManager = brickManager;
        this.scoreStorage = scoreStorage;
        highScore = scoreStorage.loadHighScore();
    }
    public void keyPressed(int keyCode) {
        if (keyCode == java.awt.event.KeyEvent.VK_LEFT) {
            movingLeft = true;
        } else if (keyCode == java.awt.event.KeyEvent.VK_RIGHT) {
            movingRight = true;
        } else if (keyCode == java.awt.event.KeyEvent.VK_SPACE) {
            if (gameState == GameState.READY) {
                ball.launch();
                gameState = GameState.RUNNING;
            }
        } else if (keyCode == java.awt.event.KeyEvent.VK_P) {
            if (gameState == GameState.RUNNING) {
                gameState = GameState.PAUSED;
            } else if (gameState == GameState.PAUSED) {
                gameState = GameState.RUNNING;
            }
        } else if (keyCode == java.awt.event.KeyEvent.VK_R) {
            resetGame();
        }
    }
    public void keyReleased(int keyCode) {
        if (keyCode == java.awt.event.KeyEvent.VK_LEFT) {
            movingLeft = false;
        } else if (keyCode == java.awt.event.KeyEvent.VK_RIGHT) {
            movingRight = false;
        }
    }
    private void resetGame() {
        paddle = new Paddle();
        ball = new Ball(paddle.getX() + GameConstants.BALL_START_X_OFFSET, paddle.getY() - GameConstants.BALL_START_Y_OFFSET);
        brickManager = new BrickManager();
        canvas.resetDrawing();
        score = 0;
        lives = GameConstants.STARTING_LIVES;
        movingLeft = false;
        movingRight = false;
        gameState = GameState.READY;
    }
    private void saveHighScore() {
        if (score > highScore) {
            highScore = score;
            scoreStorage.saveHighScore(highScore);
        }
    }
    private void checkPaddleCollision() {
        if (ball.getVy() > 0 &&
                ball.getX() + ball.getDiameter() > paddle.getX() &&
                ball.getX() < paddle.getX() + paddle.getWidth() &&
                ball.getY() + ball.getDiameter() >= paddle.getY() &&
                ball.getY() <= paddle.getY() + paddle.getHeight()) {
            ball.setY(paddle.getY() - ball.getDiameter());
            ball.bounceFromPaddle(paddle);
        }
    }
    private void checkBrickCollision() {
        for (int row = 0; row < brickManager.getRows(); row++) {
            for (int col = 0; col < brickManager.getColumns(); col++) {
                Brick brick = brickManager.getBrick(row, col);
                if (brick.isDestroyed()) {
                    continue;
                }
                double ballLeft = ball.getX();
                double ballRight = ball.getX() + ball.getDiameter();
                double ballTop = ball.getY();
                double ballBottom = ball.getY() + ball.getDiameter();
                double brickLeft = brick.getX();
                double brickRight = brick.getX() + brick.getWidth();
                double brickTop = brick.getY();
                double brickBottom = brick.getY() + brick.getHeight();

                if (ballRight > brickLeft && ballLeft < brickRight && ballBottom > brickTop && ballTop < brickBottom) {
                    double overlapX = Math.min(ballRight, brickRight) - Math.max(ballLeft, brickLeft);
                    double overlapY = Math.min(ballBottom, brickBottom) - Math.max(ballTop, brickTop);

                    if (overlapX < overlapY) {
                        ball.reverseX();
                    } else {
                        ball.reverseY();
                    }
                    score += brick.hit();
                    if (brickManager.getRemainingCount() == 0) {
                        gameState = GameState.VICTORY;
                        saveHighScore();
                    }
                    return;
                }
            }
        }
    }
    private void checkBallLost() {
        if (ball.getY() + ball.getDiameter() >= GameConstants.WINDOW_HEIGHT) {
            lives--;
            ball.setVx(0);
            ball.setVy(0);

            if (lives > 0) {
                gameState = GameState.READY;
            } else {
                gameState = GameState.GAME_OVER;
                saveHighScore();
            }
        }
    }
    public int getScore() {
        return score;
    }
    public int getLives() {
        return lives;
    }
    public int getHighScore() {
        return highScore;
    }
    public GameState getGameState() {
        return gameState;
    }
    public void update() {
        if (gameState == GameState.READY || gameState == GameState.RUNNING) {
            if (movingLeft) {
                paddle.moveLeft();
            }
            if (movingRight) {
                paddle.moveRight();
            }
        }
        if (gameState == GameState.READY) {
            ball.setX(paddle.getX() + GameConstants.BALL_START_X_OFFSET);
            ball.setY(paddle.getY() - GameConstants.BALL_START_Y_OFFSET);
        } else if (gameState == GameState.RUNNING) {
            ball.move();
            checkPaddleCollision();
            checkBrickCollision();

            if (gameState == GameState.RUNNING) {
                checkBallLost();
            }
            if (gameState == GameState.RUNNING) {
                if (ball.getX() <= 0 ||
                        ball.getX() + ball.getDiameter() >= GameConstants.WINDOW_WIDTH) {
                    ball.reverseX();
                }
                if (ball.getY() <= 0) {
                    ball.reverseY();
                }
            }
        }
        saveHighScore();
        canvas.drawPaddle(paddle);
        canvas.drawBall(ball);
        canvas.drawBricks(brickManager);
        canvas.drawHUD(score, lives, highScore);
        canvas.drawMessage(gameState);
    }
    public void start() {
        while (true) {
            update();
            try {
                Thread.sleep(GameConstants.FRAME_DELAY);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}