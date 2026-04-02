package sysImplementation;

import java.util.ArrayList;

public class Utilities {

	public static String addDelimiter(String str, char delimeter) {
		if (str == null || str.length() <= 1) {
			return str;
		}
		return str.charAt(0) + String.valueOf(delimeter)
				+ addDelimiter(str.substring(1), delimeter);
	}

	public static String getDigits(String str) {
		if (str == null || str.length() == 0) {
			return "";
		}
		char c = str.charAt(0);
		if (c >= '0' && c <= '9') {
			return c + getDigits(str.substring(1));
		}
		return getDigits(str.substring(1));
	}

	public static void replaceCharacter(char[] array, char target, char replacement) {
		changeChar(array, target, replacement, 0);
	}

	private static void changeChar(char[] array, char target, char replacement, int idx) {
		if (array == null || idx >= array.length) {
			return;
		}
		if (array[idx] == target) {
			array[idx] = replacement;
		}
		changeChar(array, target, replacement, idx + 1);
	}

	public static int getSumEven(int[] array) {
		return sumEven(array, 0);
	}

	private static int sumEven(int[] array, int idx) {
		if (array == null || idx >= array.length) {
			return 0;
		}
		int val = array[idx] % 2 == 0 ? array[idx] : 0;
		return val + sumEven(array, idx + 1);
	}

	public static ArrayList<Integer> getListRowIndices(int[][] array, int rowLength) {
		ArrayList<Integer> list = new ArrayList<>();
		collectRows(array, rowLength, 0, list);
		return list;
	}

	private static void collectRows(int[][] array, int rowLength, int idx,
			ArrayList<Integer> list) {
		if (array == null || idx >= array.length) {
			return;
		}
		if (array[idx] != null && array[idx].length == rowLength) {
			list.add(idx);
		}
		collectRows(array, rowLength, idx + 1, list);
	}

	public static int replaceCells(char[][] array, int x, int y,
			char target, char replacement) {

		if (array == null || x >= array.length) {
			return 0;
		}

		if (array[x] == null || y >= array[x].length) {
			return replaceCells(array, x + 1, 0, target, replacement);
		}

		int count = 0;
		if (array[x][y] == target) {
			array[x][y] = replacement;
			count = 1;
		}

		return count + replaceCells(array, x, y + 1, target, replacement);
	}
}
