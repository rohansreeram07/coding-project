
package system;

import gui.app.DrawingApp;

public class VerticalBars implements Diagram {

    private char[][] board;
    private final int anim;

    public VerticalBars(int rows, int cols, int bars,
                        char c1, char c2, char c3,
                        int animationType) {

        this.anim = animationType;
        String s = DrawingApp.getVerticalBars(rows, cols, bars, c1, c2, c3);
        this.board = fromString(s);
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
        return board.length == 0 ? 0 : board[0].length;
    }

    @Override
    public char[][] nextAnimationStep() {
        if (anim == 1) {
            TwoDimArrayUtil.rotateLeftOneColumn(board);
        } else if (anim == 2) {
            
            int cols = board[0].length;
            for (int r = 0; r < board.length; r++) {
                char last = board[r][cols - 1];
                for (int c = cols - 1; c > 0; c--) board[r][c] = board[r][c - 1];
                board[r][0] = last;
            }
        }
        return getBoard();
    }

    private char[][] fromString(String s) {
        String[] lines = s.split("\n");
        char[][] arr = new char[lines.length][];
        for (int i = 0; i < lines.length; i++) {
            arr[i] = lines[i].toCharArray();
        }
        return arr;
    }
}
