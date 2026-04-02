package system;

import gui.app.DrawingApp;

public class HorizontalBars implements Diagram {

    private char[][] board;
    private final int anim;

    public HorizontalBars(int rows, int cols, int bars,
                          char c1, char c2, char c3,
                          int animationType) {

        this.anim = animationType;
        String s = DrawingApp.getHorizontalBars(rows, cols, bars, c1, c2, c3);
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
            TwoDimArrayUtil.rotateTopOneRow(board);
        } else if (anim == 2) {
            
            char[] last = board[board.length - 1];
            for (int r = board.length - 1; r > 0; r--) {
                board[r] = board[r - 1];
            }
            board[0] = last;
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
