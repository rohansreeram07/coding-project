package system;

public class CombineTopBottom implements Diagram {

    private final Diagram top;
    private final Diagram bottom;
    private final int gap;
    private char[][] board;

    public CombineTopBottom(Diagram top, Diagram bottom, int gap) {
        if (top == null || bottom == null || gap < 0)
            throw new IllegalArgumentException();
        this.top = top;
        this.bottom = bottom;
        this.gap = gap;
        rebuild();
    }

   
    private void rebuild() {
        char[][] T = top.getBoard();
        char[][] B = bottom.getBoard();

        int topCols = (T.length == 0 ? 0 : T[0].length);
        int botCols = (B.length == 0 ? 0 : B[0].length);
        int cols = Math.max(topCols, botCols);

        int rows = T.length + gap + B.length;
        board = new char[rows][cols];

        
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                board[r][c] = '.';

        
        for (int r = 0; r < T.length; r++)
            for (int c = 0; c < T[r].length; c++)
                board[r][c] = T[r][c];

       
        int start = T.length + gap;
        for (int r = 0; r < B.length; r++)
            for (int c = 0; c < B[r].length; c++)
                board[start + r][c] = B[r][c];
    }

    @Override
    public char[][] getBoard() {
        return TwoDimArrayUtil.copy2D(board);
    }

   
    @Override
    public char[][] nextAnimationStep() {

        
        top.nextAnimationStep();
        bottom.nextAnimationStep();

        
        rebuild();

        
        if (board.length > 1 && board[0].length > 0) {
            int rows = board.length;
            int cols = board[0].length;

            for (int c = 0; c < cols; c++) {
                char first = board[0][c];
                for (int r = 0; r < rows - 1; r++)
                    board[r][c] = board[r + 1][c];
                board[rows - 1][c] = first;
            }
        }

        return TwoDimArrayUtil.copy2D(board);
    }

    @Override
    public int getNumberRows() {
        return board.length;
    }

    @Override
    public int getNumberCols() {
        return board.length == 0 ? 0 : board[0].length;
    }
}
