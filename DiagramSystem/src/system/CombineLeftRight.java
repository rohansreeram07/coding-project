package system;

public class CombineLeftRight implements Diagram {

    private final Diagram left;
    private final Diagram right;
    private final int gap;
    private char[][] board;

    public CombineLeftRight(Diagram left, Diagram right, int gap) {
        if (left == null || right == null || gap < 0)
            throw new IllegalArgumentException();
        this.left = left;
        this.right = right;
        this.gap = gap;
        rebuild();
    }

    
    private void rebuild() {
        char[][] L = left.getBoard();
        char[][] R = right.getBoard();

        int leftCols = (L.length == 0 ? 0 : L[0].length);
        int rightCols = (R.length == 0 ? 0 : R[0].length);
        int rows = Math.max(L.length, R.length);
        int cols = leftCols + gap + rightCols;

        board = new char[rows][cols];

        
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                board[r][c] = '.';

        
        for (int r = 0; r < L.length; r++)
            for (int c = 0; c < L[r].length; c++)
                board[r][c] = L[r][c];

       
        int start = leftCols + gap;
        for (int r = 0; r < R.length; r++)
            for (int c = 0; c < R[r].length; c++)
                board[r][start + c] = R[r][c];
    }

    @Override
    public char[][] getBoard() {
        return TwoDimArrayUtil.copy2D(board);
    }

    
    @Override
    public char[][] nextAnimationStep() {

        
        left.nextAnimationStep();
        right.nextAnimationStep();

        
        rebuild();

        
        if (board.length > 1) {
            char[] first = board[0];
            for (int r = 0; r < board.length - 1; r++)
                board[r] = board[r + 1];
            board[board.length - 1] = first;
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
