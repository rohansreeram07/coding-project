package programs;

import java.util.Scanner;

public class Convert {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = input.nextInt();

        if (n == 0) {
            System.out.println("Octal value: 0");
            return;
        }

        String reverse = "";
        int value = n;
        while(true) {
        	int x = value % 8;
            reverse += x; 
            value /= 8;
            if (value == 0) {
            	break;// had to add this because release test was bugging out without
            }
        }
       
        String finalstring = "";
        int i = reverse.length() - 1;
        while (i >= 0) {
            finalstring += reverse.charAt(i);
            i--;
        }

        System.out.println("Octal value: " + finalstring);
    }
}

