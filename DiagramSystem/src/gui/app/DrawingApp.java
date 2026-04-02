package gui.app;

import java.util.Random;

public class DrawingApp {

    
    public static String getRectangle(int maxRows, int maxCols, char symbol) {
        if (maxRows < 1 || maxCols < 1) {
            return null;
        }
        StringBuilder out = new StringBuilder(maxRows * (maxCols + 1));
        for (int r = 0; r < maxRows; r++) {
            for (int c = 0; c < maxCols; c++) {
                out.append(symbol);
            }
            if (r != maxRows - 1) {
                out.append('\n');
            }
        }
        return out.toString();
    }

    
    public static String getFlag(int size, char color1, char color2, char color3) {
        if (size < 3) {
            return null;
        }

        int rows = size * 2;
        int cols = size * 5;
        int mid1 = rows / 2 - 1; 
        int mid2 = rows / 2;     

        StringBuilder out = new StringBuilder(rows * (cols + 1));

        for (int r = 0; r < rows; r++) {
           
            char band = color3;
            if (r == 0 || r == rows - 1 || r == mid1 || r == mid2) {
                band = color2;
            }

            
            int leftLimit = Math.min(r, rows - 1 - r); 

            for (int c = 0; c < cols; c++) {
                char ch = band;

               
                if (c <= leftLimit) {
                    ch = color1;
                }

                
                if ((r == 0 || r == rows - 1) && c == 0) {
                    ch = color1;
                }

                out.append(ch);
            }

            if (r != rows - 1) {
                out.append('\n');
            }
        }
        return out.toString();
    }

   
    public static String getHorizontalBars(int maxRows, int maxCols, int bars,
                                           char color1, char color2, char color3) {
        if (maxRows < 1 || maxCols < 1 || bars < 1) return null;
        if (!isValidColor(color1) || !isValidColor(color2) || !isValidColor(color3)) return null;

        int base = maxRows / bars;           
        if (base < 1) return null;           
        int total = base * bars;             

        StringBuilder out = new StringBuilder(total * (maxCols + 1));
        int written = 0;

        for (int b = 0; b < bars; b++) {
            char use = pickCyclicColor(b, color1, color2, color3);
            for (int h = 0; h < base; h++) {
                for (int c = 0; c < maxCols; c++) out.append(use);
                written++;
                if (written != total) out.append('\n');
            }
        }
        return out.toString();
    }

    
    public static String getVerticalBars(int maxRows, int maxCols, int bars,
                                         char color1, char color2, char color3) {
        if (maxRows < 1 || maxCols < 1 || bars < 1) {
            return null;
        }
        if (!isValidColor(color1) || !isValidColor(color2) || !isValidColor(color3)) {
            return null;
        }

        int base = maxCols / bars;     
        if (base < 1) return null;     
        int totalCols = base * bars;   

        StringBuilder out = new StringBuilder(maxRows * (totalCols + 1));
        for (int r = 0; r < maxRows; r++) {
            for (int b = 0; b < bars; b++) {
                char use = pickCyclicColor(b, color1, color2, color3);
                for (int w = 0; w < base; w++) {
                    out.append(use);
                }
            }
            if (r != maxRows - 1) {
                out.append('\n');
            }
        }
        return out.toString();
    }

    
    public static char getRandomColor(Random random) {
        char[] options = {'R', 'G', 'B', 'Y', '*', '.'};
        int idx = random.nextInt(options.length);
        return options[idx];
    }

    private static char pickCyclicColor(int index, char c1, char c2, char c3) {
        int m = index % 3;
        if (m == 0) {
            return c1;
        } else if (m == 1) {
            return c2;
        } else {
            return c3;
        }
    }

    private static boolean isValidColor(char color) {
        if (color == 'R') return true;
        if (color == 'G') return true;
        if (color == 'B') return true;
        if (color == 'Y') return true;
        if (color == '*') return true;
        if (color == '.') return true;
        return false;
    }
}
