
package system;

public class TwoDimArrayUtil {

   
    public static char[][] copy2D(char[][] arr) {
        if (arr == null) return null;
        char[][] out = new char[arr.length][];
        for (int r = 0; r < arr.length; r++) {
            if (arr[r] == null) {
                out[r] = null;
            } else {
                out[r] = new char[arr[r].length];
                for (int c = 0; c < arr[r].length; c++) {
                    out[r][c] = arr[r][c];
                }
            }
        }
        return out;
    }

   
    public static boolean isRagged(char[][] arr) {
        if (arr == null) throw new IllegalArgumentException();
        if (arr.length == 0) return false;
        int cols = (arr[0] == null ? -1 : arr[0].length);
        for (int r = 1; r < arr.length; r++) {
            int len = (arr[r] == null ? -1 : arr[r].length);
            if (len != cols) return true;
        }
        return false;
    }

   
    public static void rotateTopOneRow(char[][] arr) {
        if (arr == null) throw new IllegalArgumentException();
        if (arr.length <= 1) return;
        if (isRagged(arr)) throw new IllegalArgumentException();

        char[] first = arr[0];
        for (int r = 0; r < arr.length - 1; r++) {
            arr[r] = arr[r + 1];
        }
        arr[arr.length - 1] = first;
    }

   
    public static void rotateLeftOneColumn(char[][] arr) {
        if (arr == null) throw new IllegalArgumentException();
        if (arr.length == 0) return;
        if (isRagged(arr)) throw new IllegalArgumentException();
        if (arr[0].length <= 1) return;

        int cols = arr[0].length;
        for (int r = 0; r < arr.length; r++) {
            char tmp = arr[r][0];
            for (int c = 0; c < cols - 1; c++) {
                arr[r][c] = arr[r][c + 1];
            }
            arr[r][cols - 1] = tmp;
        }
    }

    
    public static char[][] appendTopBottom(char[][] top, char[][] bottom) {
        if (top == null || bottom == null) throw new IllegalArgumentException();

        char[][] out = new char[top.length + bottom.length][];

        for (int r = 0; r < top.length; r++) {
            out[r] = copyRow(top[r]);
        }
        for (int r = 0; r < bottom.length; r++) {
            out[top.length + r] = copyRow(bottom[r]);
        }

        return out;
    }

    public static char[][] appendLeftRight(char[][] left, char[][] right) {
        if (left == null || right == null) throw new IllegalArgumentException();

        int rows = Math.max(left.length, right.length);
        char[][] out = new char[rows][];

        for (int r = 0; r < rows; r++) {
            char[] L = (r < left.length ? left[r] : new char[0]);
            char[] R = (r < right.length ? right[r] : new char[0]);

            out[r] = new char[L.length + R.length];

            for (int c = 0; c < L.length; c++) out[r][c] = L[c];
            for (int c = 0; c < R.length; c++) out[r][L.length + c] = R[c];
        }

        return out;
    }

    private static char[] copyRow(char[] row) {
        if (row == null) return null;
        char[] out = new char[row.length];
        System.arraycopy(row, 0, out, 0, row.length);
        return out;
    }
}
