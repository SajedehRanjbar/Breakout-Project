public class BrickManager {
    private Brick[][] bricks;

    public BrickManager() {
        bricks = new Brick[GameConstants.BRICK_ROWS][GameConstants.BRICK_COLUMNS];

        for (int row = 0; row < GameConstants.BRICK_ROWS; row++) {
            for (int col = 0; col < GameConstants.BRICK_COLUMNS; col++) {
                double x = GameConstants.BRICK_START_X + col * (GameConstants.BRICK_WIDTH + GameConstants.BRICK_HORIZONTAL_GAP);
                double y = GameConstants.BRICK_START_Y + row * (GameConstants.BRICK_HEIGHT + GameConstants.BRICK_VERTICAL_GAP);

                bricks[row][col] = new Brick(x, y);
            }
        }
    }
    public Brick getBrick(int row, int col) {
        return bricks[row][col];
    }
    public int getRows() {
        return GameConstants.BRICK_ROWS;
    }
    public int getColumns() {
        return GameConstants.BRICK_COLUMNS;
    }
    public int getRemainingCount() {
        int count = 0;

        for (int row = 0; row < GameConstants.BRICK_ROWS; row++) {
            for (int col = 0; col < GameConstants.BRICK_COLUMNS; col++) {

                if (!bricks[row][col].isDestroyed()) {
                    count++;
                }
            }
        }
        return count;
    }
}