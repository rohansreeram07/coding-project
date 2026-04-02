package programs;

import java.util.Random;
import java.util.Scanner;

public class ThrowDie {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("How many times to throw a die?: ");
        int repetitions = input.nextInt();
        System.out.print("Enter seed: ");
        long seed = input.nextLong();

        Random gen = new Random(seed);
        int count = 1;
        while (count <= repetitions) {
            int face = gen.nextInt(6) + 1;
            System.out.println("Throw #" + count);
            if (face == 1) {
                System.out.println("...");
                System.out.println(".0.");
                System.out.println("...");
            } else if (face == 2) {
                System.out.println("0..");
                System.out.println("...");
                System.out.println("..0");
            } else if (face == 3) {
                System.out.println("0..");
                System.out.println(".0.");
                System.out.println("..0");
            } else if (face == 4) {
                System.out.println("0.0");
                System.out.println("...");
                System.out.println("0.0");
            } else if (face == 5) {
                System.out.println("0.0");
                System.out.println(".0.");
                System.out.println("0.0");
            } else { 
                System.out.println("0.0");
                System.out.println("0.0");
                System.out.println("0.0");
                
        }
            count+=1;
    }
        
}
}
