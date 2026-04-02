package system;

import gui.app.DrawingApp;

public class Flag implements Diagram {

    private char[][] board;
    private final int anim;

    public Flag(int size, char c1, char c2, char c3, int animationType) {
        this.anim = animationType;

       
        int rows = size * 3;
        int cols = size * 5;
        board = new char[rows][cols];

        for (int r = 0; r < rows; r++) {
            char fill = (r < size ? c1 : (r < size * 2 ? c2 : c3));
            for (int c = 0; c < cols; c++) {
                board[r][c] = fill;
            }
        }
    }

    @Override
    public char[][] getBoard() {
        return TwoDimArrayUtil.copy2D(board);
    }

    @Override
    public int getNumberRows() {
        return board.length;
    }

    @Override
    public int getNumberCols() {
        return (board.length == 0 ? 0 : board[0].length);
    }

    @Override
    public char[][] nextAnimationStep() {
        

        if (board.length == 0 || board[0].length <= 1) return getBoard();

        int cols = board[0].length;

        if (anim == 1) {
            TwoDimArrayUtil.rotateLeftOneColumn(board);
        } else if (anim == 2) {
           
            for (int r = 0; r < board.length; r++) {
                char last = board[r][cols - 1];
                for (int c = cols - 1; c > 0; c--) board[r][c] = board[r][c - 1];
                board[r][0] = last;
            }
        }

        return getBoard();
    }
}
