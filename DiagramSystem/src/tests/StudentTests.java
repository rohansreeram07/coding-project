package tests;

import static org.junit.Assert.*;

import org.junit.Test;

import system.TwoDimArrayUtil;
import system.HorizontalBars;
import system.VerticalBars;
import system.Flag;
import system.CombineLeftRight;
import system.CombineTopBottom;

import gui.app.DrawingApp;

public class StudentTests {

  

    @Test
    public void test01_rotateTopOneRow_basic() {
        char[][] arr = {
                {'A','A'},
                {'B','B'},
                {'C','C'}
        };
        TwoDimArrayUtil.rotateTopOneRow(arr);

        assertArrayEquals(
            new char[][] {
                {'B','B'},
                {'C','C'},
                {'A','A'}
            },
            arr
        );
    }

    @Test
    public void test02_rotateLeftOneColumn_basic() {
        char[][] arr = {
                {'A','B','C'},
                {'D','E','F'}
        };
        TwoDimArrayUtil.rotateLeftOneColumn(arr);

        assertArrayEquals(
            new char[][] {
                {'B','C','A'},
                {'E','F','D'}
            }, arr
        );
    }

    @Test(expected = IllegalArgumentException.class)
    public void test03_rotate_ragged_throws() {
        char[][] arr = {
                {'A','A'},
                {'B'}
        };
        TwoDimArrayUtil.rotateTopOneRow(arr);
    }

    @Test
    public void test04_appendLeftRight_anyShapes() {
        char[][] L = { {'A','A'}, {'B'} };
        char[][] R = { {'X'}, {'Y','Y','Y'}, {'Z'} };

        char[][] result = TwoDimArrayUtil.appendLeftRight(L, R);

        assertArrayEquals(
            new char[][] {
                {'A','A','X'},
                {'B','Y','Y','Y'},
                {'Z'}                
            }, result
        );
    }

    @Test
    public void test05_appendTopBottom_anyShapes() {
        char[][] T = { {'A','A'}, {'B'} };
        char[][] B = { {'X'}, {'Y','Y','Y'} };

        char[][] result = TwoDimArrayUtil.appendTopBottom(T, B);

        assertArrayEquals(
            new char[][] {
                {'A','A'},
                {'B'},
                {'X'},
                {'Y','Y','Y'}
            }, result
        );
    }

    

    @Test
    public void test06_horizontalBars_initial() {
        HorizontalBars hb =
            new HorizontalBars(6, 5, 3, 'R', 'G', 'B', 1);

        String expect = DrawingApp.getHorizontalBars(6,5,3,'R','G','B');
        assertArrayEquals(parse(expect), hb.getBoard());
    }

    @Test
    public void test07_horizontalBars_animate_up() {
        HorizontalBars hb =
            new HorizontalBars(6, 5, 3, 'R', 'G', 'B', 1);

        char[][] before = hb.getBoard();
        hb.nextAnimationStep();
        char[][] after = hb.getBoard();

        assertArrayEquals(before[1], after[0]);
    }

    @Test
    public void test08_verticalBars_initial() {
        VerticalBars vb =
            new VerticalBars(4, 9, 3, 'R', 'G', 'B', 1);

        String expect = DrawingApp.getVerticalBars(4,9,3,'R','G','B');
        assertArrayEquals(parse(expect), vb.getBoard());
    }

    @Test
    public void test09_verticalBars_rotateLeft() {
        VerticalBars vb =
            new VerticalBars(3, 6, 3, 'R','G','B', 1);

        char[][] before = vb.getBoard();
        vb.nextAnimationStep();
        char[][] after = vb.getBoard();

        assertEquals(before[0][1], after[0][0]);
    }

    @Test
    public void test10_flag_initial() {
        Flag f = new Flag(3, 'R','G','B', 1);

        String expect = DrawingApp.getFlag(3,'R','G','B');
        assertArrayEquals(parse(expect), f.getBoard());
    }

    @Test
    public void test11_flag_rotateLeft() {
        Flag f = new Flag(3, 'R','G','B', 1);
        char[][] b = f.getBoard();

        f.nextAnimationStep();
        char[][] a = f.getBoard();

        assertEquals(b[0][1], a[0][0]);
    }

   

    @Test
    public void test12_combineLeftRight_dims() {
        HorizontalBars hb =
            new HorizontalBars(4,4,2,'R','G','B',1);
        VerticalBars vb =
            new VerticalBars(4,6,2,'R','G','B',1);

        CombineLeftRight c = new CombineLeftRight(hb, vb, 2);

        assertEquals(4, c.getNumberRows());
        assertEquals(4 + 2 + 6, c.getNumberCols());
    }

    @Test
    public void test13_combineLeftRight_anim() {
        HorizontalBars hb =
            new HorizontalBars(4,4,2,'R','G','B',1);
        VerticalBars vb =
            new VerticalBars(4,6,2,'R','G','B',1);

        CombineLeftRight c = new CombineLeftRight(hb, vb, 2);

        char[][] before = c.getBoard();
        c.nextAnimationStep();
        char[][] after = c.getBoard();

        assertNotEquals(before[0][0], after[0][0]);
    }

    @Test
    public void test14_combineTopBottom_dims() {
        HorizontalBars hb =
            new HorizontalBars(3,5,1,'R','G','B',1);
        Flag f =
            new Flag(3,'R','G','B',1);

        CombineTopBottom c = new CombineTopBottom(hb, f, 1);

        assertEquals(3 + 1 + f.getNumberRows(), c.getNumberRows());
    }

    @Test
    public void test15_combineTopBottom_anim() {
        HorizontalBars hb =
            new HorizontalBars(3,5,1,'R','G','B',1);
        Flag f =
            new Flag(3,'R','G','B',1);

        CombineTopBottom c = new CombineTopBottom(hb, f, 1);

        char[][] before = c.getBoard();
        c.nextAnimationStep();
        char[][] after = c.getBoard();

        assertNotEquals(before[0][0], after[0][0]);
    }

   
    private static char[][] parse(String s) {
        String[] lines = s.split("\n");
        char[][] out = new char[lines.length][];
        for (int i = 0; i < lines.length; i++) out[i] = lines[i].toCharArray();
        return out;
    }
}
