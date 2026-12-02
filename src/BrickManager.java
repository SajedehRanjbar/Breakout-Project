public class BrickManager {
    private static final int ROWS = 5;
    private static final int COLUMNS = 8;
    private static final int START_X = 39;
    private static final int START_Y = 60;
    private static final int HORIZONTAL_GAP = 6;
    private static final int VERTICAL_GAP = 6;
    private Brick[][] bricks;

    public BrickManager() {
        bricks = new Brick[ROWS][COLUMNS];

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {
                double x = START_X + col * (85 + HORIZONTAL_GAP);
                double y = START_Y + row * (25 + VERTICAL_GAP);

                bricks[row][col] = new Brick(x, y);
            }
        }
    }
    public Brick getBrick(int row, int col) {
        return bricks[row][col];
    }
    public int getRows() {
        return ROWS;
    }
    public int getColumns() {
        return COLUMNS;
    }
    public int getRemainingCount() {
        int count = 0;

        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLUMNS; col++) {

                if (!bricks[row][col].isDestroyed()) {
                    count++;
                }
            }
        }
        return count;
    }
}