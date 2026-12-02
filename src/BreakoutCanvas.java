import acm.graphics.GRect;
import acm.graphics.GOval;
import acm.graphics.GLabel;
import acm.program.GraphicsProgram;
import java.awt.Color;

public class BreakoutCanvas {
    private GraphicsProgram program;
    private GRect paddleShape;
    private GRect[][] brickShapes;
    private GOval ballShape;
    private GLabel scoreLabel;
    private GLabel livesLabel;
    private GLabel highScoreLabel;
    private GLabel messageLabel;

    public BreakoutCanvas(GraphicsProgram program) {
        this.program = program;
    }
    public void drawPaddle(Paddle paddle) {
        if (paddleShape == null) {
            paddleShape = new GRect(paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
            paddleShape.setFilled(true);
            paddleShape.setFillColor(Color.WHITE);
            program.add(paddleShape);
        } else {
            paddleShape.setLocation(paddle.getX(), paddle.getY());
        }
    }
    public void drawBricks(BrickManager brickManager) {
        if (brickShapes == null ||
                brickShapes.length != brickManager.getRows() ||
                brickShapes[0].length != brickManager.getColumns()) {
            brickShapes = new GRect[brickManager.getRows()][brickManager.getColumns()];
        }
        for (int row = 0; row < brickManager.getRows(); row++) {
            for (int col = 0; col < brickManager.getColumns(); col++) {
                Brick brick = brickManager.getBrick(row, col);

                if (!brick.isDestroyed()) {
                    if (brickShapes[row][col] == null) {
                        brickShapes[row][col] = new GRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
                        brickShapes[row][col].setFilled(true);
                        Color[] colors = {Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN, Color.CYAN};
                        brickShapes[row][col].setFillColor(colors[row]);
                        program.add(brickShapes[row][col]);
                    }
                } else {
                    if (brickShapes[row][col] != null) {
                        program.remove(brickShapes[row][col]);
                        brickShapes[row][col] = null;
                    }
                }
            }
        }
    }
    public void drawBall(Ball ball) {
        if (ballShape == null) {
            ballShape = new GOval(ball.getX(), ball.getY(), ball.getDiameter(), ball.getDiameter());
            ballShape.setFilled(true);
            ballShape.setFillColor(Color.WHITE);
            program.add(ballShape);
        } else {
            ballShape.setLocation(ball.getX(), ball.getY());
        }
    }
    public void drawHUD(int score, int lives, int highScore) {
        if (scoreLabel == null) {
            scoreLabel = new GLabel("");
            livesLabel = new GLabel("");
            highScoreLabel = new GLabel("");
            scoreLabel.setColor(Color.WHITE);
            livesLabel.setColor(Color.WHITE);
            highScoreLabel.setColor(Color.WHITE);
            program.add(scoreLabel, GameConstants.SCORE_LABEL_X, GameConstants.HUD_LABEL_Y);
            program.add(livesLabel, GameConstants.LIVES_LABEL_X, GameConstants.HUD_LABEL_Y);
            program.add(highScoreLabel, GameConstants.HIGH_SCORE_LABEL_X, GameConstants.HUD_LABEL_Y);
        }
        scoreLabel.setLabel("Score: " + score);
        livesLabel.setLabel("Lives: " + lives);
        highScoreLabel.setLabel("High Score: " + highScore);
    }
    public void drawMessage(GameState state) {
        String message = "";
        if (state == GameState.READY) {
            message = "Press SPACE to start";
        } else if (state == GameState.PAUSED) {
            message = "PAUSED - Press P to resume";
        } else if (state == GameState.GAME_OVER) {
            message = "GAME OVER - Press R to restart";
        } else if (state == GameState.VICTORY) {
            message = "YOU WIN! - Press R to play again";
        }
        if (message.isEmpty()) {
            if (messageLabel != null) {
                program.remove(messageLabel);
                messageLabel = null;
            }
            return;
        }
        if (messageLabel == null) {
            messageLabel = new GLabel(message);
            messageLabel.setColor(Color.WHITE);
            messageLabel.setFont("SansSerif-bold-20");
            program.add(messageLabel);
        } else {
            messageLabel.setLabel(message);
        }
        double x = (GameConstants.WINDOW_WIDTH - messageLabel.getWidth()) / 2.0;
        messageLabel.setLocation(x, GameConstants.MESSAGE_Y);
    }
    public void resetDrawing() {
        if (paddleShape != null) {
            program.remove(paddleShape);
            paddleShape = null;
        }
        if (ballShape != null) {
            program.remove(ballShape);
            ballShape = null;
        }
        if (brickShapes != null) {
            for (int row = 0; row < brickShapes.length; row++) {
                for (int col = 0; col < brickShapes[row].length; col++) {
                    if (brickShapes[row][col] != null) {
                        program.remove(brickShapes[row][col]);
                        brickShapes[row][col] = null;
                    }
                }
            }
            brickShapes = null;
        }
    }
}