package system;


public interface Diagram {
    char[][] getBoard();

    char[][] nextAnimationStep();

    int getNumberRows();

    int getNumberCols();
}
