package programs;

import java.util.Scanner;

public class ColorGenerator {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Do you want red? (Yes/Yeah/No): ");
        String red = input.nextLine().toUpperCase();

        System.out.print("Do you want green and blue? (Yes/Yeah/No): ");
        String gob = input.nextLine().toUpperCase();

        String color = "#";

        if (red.equals("YES") || red.equals("YEAH")) {
            color += "FF";
        } else {
            color += "00";
        }

        if (gob.equals("YES") || gob.equals("YEAH")) {
            color += "FFFF";
        } else {
            color += "0000";
        }

        System.out.print("Final Color: " + color);
	}
}