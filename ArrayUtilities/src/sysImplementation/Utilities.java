package sysImplementation;

public class Utilities {

    public Utilities() {}

   
    public static int[] filter(int[] inputArray, int lowerLimit, int upperLimit) {
        if (inputArray == null) {
            return null;
        }

        int kept = 0;
        for (int v : inputArray) {
            if (v >= lowerLimit && v <= upperLimit) kept++;
        }

        int[] out = new int[kept];
        int w = 0;
        for (int v : inputArray) {
            if (v >= lowerLimit && v <= upperLimit) out[w++] = v;
        }
        return out;
    }

    
    public static String getArrayString(int[] inputArray, char separator) {
        if (inputArray == null || inputArray.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(inputArray[0]);
        for (int i = 1; i < inputArray.length; i++) {
            sb.append(separator).append(inputArray[i]);
        }
        return sb.toString();
    }

   
    public static int getInstances(int[] inputArray, int lowerLimit, int upperLimit) {
        if (inputArray == null) {
            return 0;
        }
        int count = 0;
        for (int v : inputArray) {
            if (v >= lowerLimit && v <= upperLimit) count++;
        }
        return count;
    }

   
    public static void rotate(int[] inputArray, boolean leftRotation, int positions) {
        if (inputArray == null || inputArray.length < 2) {
            return;
        }

        int n = inputArray.length;

        
        int k = positions % n;
        if (k < 0) k += n;
        if (!leftRotation) {
            
            k = (n - k) % n;
        }
        if (k == 0) return;

        
        reverse(inputArray, 0, k - 1);
        reverse(inputArray, k, n - 1);
        reverse(inputArray, 0, n - 1);
    }

    
    private static void reverse(int[] a, int i, int j) {
        while (i < j) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
            i++; j--;
        }
    }

  
    public static StringBuffer[] getArrayStringsLongerThan(StringBuffer[] inputArray, int minLength) {
        if (inputArray == null) {
            return null;
        }

        int keep = 0;
        for (int i = 0; i < inputArray.length; i++) {
            StringBuffer sb = inputArray[i];
            if (sb != null && sb.length() > minLength) keep++;
        }

        StringBuffer[] out = new StringBuffer[keep];
        int w = 0;
        for (int i = 0; i < inputArray.length; i++) {
            StringBuffer sb = inputArray[i];
            if (sb != null && sb.length() > minLength) {
                out[w++] = new StringBuffer(sb.toString());
            }
        }
        return out;
    }
}
