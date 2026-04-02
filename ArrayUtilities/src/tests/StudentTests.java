package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import sysImplementation.Utilities;


public class StudentTests {

  

    @Test
    public void filter_inclusiveRange_basic() {
        int[] input = { -3, 0, 2, 5, 9 };
        int[] actual = Utilities.filter(input, 0, 5);
        assertArrayEquals(new int[] { 0, 2, 5 }, actual);          
        assertArrayEquals(new int[] { -3, 0, 2, 5, 9 }, input);    
    }

    @Test
    public void filter_allValuesOutOfRange_returnsEmpty() {
        int[] input = { 10, 11, 12 };
        assertArrayEquals(new int[] {}, Utilities.filter(input, -5, 5));
    }

    @Test
    public void filter_nullArray_returnsNull() {
        assertNull(Utilities.filter(null, 0, 100));
    }

    @Test
    public void filter_edgeBounds_singleValueMatch() {
        int[] input = { 5, 6, 7 };
        assertArrayEquals(new int[] { 6 }, Utilities.filter(input, 6, 6));
    }

    

    @Test
    public void getArrayString_nullOrEmpty_returnsEmptyString() {
        assertEquals("", Utilities.getArrayString(null, ','));
        assertEquals("", Utilities.getArrayString(new int[] {}, ','));
    }

    @Test
    public void getArrayString_basicJoin_noTrailingSeparator() {
        assertEquals("1,2,3", Utilities.getArrayString(new int[] { 1, 2, 3 }, ','));
        assertEquals("7|7|8", Utilities.getArrayString(new int[] { 7, 7, 8 }, '|'));
    }

   
    @Test
    public void getInstances_countsInclusiveRange() {
        int[] input = { -2, -1, 0, 1, 2, 2 };
       
        assertEquals(5, Utilities.getInstances(input, -1, 2));
    }

    @Test
    public void getInstances_nullOrEmpty_returnsZero() {
        assertEquals(0, Utilities.getInstances(null, -100, 100));
        assertEquals(0, Utilities.getInstances(new int[] {}, 0, 0));
    }

   
    @Test
    public void rotate_left_basic() {
        int[] input = { 1, 2, 3, 4, 5 };
        Utilities.rotate(input, true, 2);
        assertArrayEquals(new int[] { 3, 4, 5, 1, 2 }, input);
    }

    @Test
    public void rotate_right_basic() {
        int[] input = { 1, 2, 3, 4, 5 };
        Utilities.rotate(input, false, 1);
        assertArrayEquals(new int[] { 5, 1, 2, 3, 4 }, input);
    }

    @Test
    public void rotate_largeAndNegativePositions_normalized() {
        int[] a = { 1, 2, 3 };
        Utilities.rotate(a, true, 100);   
        assertArrayEquals(new int[] { 2, 3, 1 }, a);

        int[] b = { 1, 2, 3, 4 };
        Utilities.rotate(b, false, -1);  
        assertArrayEquals(new int[] { 2, 3, 4, 1 }, b);
    }

    @Test
    public void rotate_zeroModuloLength_and_null_noOp() {
        int[] a = { 9, 8, 7 };
        Utilities.rotate(a, true, 0);    
        assertArrayEquals(new int[] { 9, 8, 7 }, a);

        int[] b = { 9, 8, 7 };
        Utilities.rotate(b, false, 3);    
        assertArrayEquals(new int[] { 9, 8, 7 }, b);

       
        Utilities.rotate(null, true, 5);
    }

    @Test
    public void rotate_lengthOne_noOp() {
        int[] single = { 42 };
        Utilities.rotate(single, true, 10);
        assertArrayEquals(new int[] { 42 }, single);
    }

   

    @Test
    public void getArrayStringsLongerThan_basicStrictlyGreater() {
        StringBuffer[] input = {
            new StringBuffer("hi"),       
            new StringBuffer("there"),    
            null,
            new StringBuffer("yo"),       
            new StringBuffer("compute")   
        };
      
        StringBuffer[] out = Utilities.getArrayStringsLongerThan(input, 2);
        assertEquals(2, out.length);
        assertEquals("there", out[0].toString());
        assertEquals("compute", out[1].toString());

        
        input[1].append("X");
        assertEquals("there", out[0].toString());
    }

    @Test
    public void getArrayStringsLongerThan_allFilteredOrNullInput() {
        StringBuffer[] input = {
            new StringBuffer("a"),
            new StringBuffer("bb")
        };
        assertEquals(0, Utilities.getArrayStringsLongerThan(input, 5).length);
        assertNull(Utilities.getArrayStringsLongerThan(null, 1));
    }


    @Test
    public void debugPrint_example() {
        int[] input = { 1, 2, 3, 4, 5 };
        Utilities.rotate(input, false, 2);
        System.out.println("After right rotate by 2: " + Utilities.getArrayString(input, ','));
        assertArrayEquals(new int[] { 4, 5, 1, 2, 3 }, input);
    }
}
