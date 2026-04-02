package programs;

import java.util.Scanner;

public class Access {
    public static void main(String[] args) {
        final String pass = "terps";
        final int number = 1847;
        final int attemptlimit = 3;

        Scanner input = new Scanner(System.in);
        boolean granted = false;
        boolean quit = false;
        int attempts = 0;

        while (attempts < attemptlimit) {
            System.out.print("Enter password: ");
            String entry = input.next(); 

            if ("quit".equals(entry)) {
                quit = true;
                break;
            }

            System.out.print("Enter number: ");
            int num = input.nextInt();

            if (pass.equals(entry) && num == number) {
                System.out.println("Access Granted");
                granted = true;
                break;
            } else {
                System.out.println("Wrong credentials");
                attempts++;
            }
        }

        if (!granted) {
            System.out.println("Access Denied");
        }
    }
}
