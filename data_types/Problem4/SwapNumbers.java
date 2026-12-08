import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first integer (a): ");
        int a = input.nextInt();

        System.out.print("Enter second integer (b): ");
        int b = input.nextInt();

        System.out.println("Before swap: a = " + a + ", b = " + b);

        // Swap two int values without a temporary third variable
        a = a + b; // a now holds the combined sum
        b = a - b; // b becomes original a: (a + b) - b
        a = a - b; // a becomes original b: (a + b) - original a

        System.out.println("After swap:  a = " + a + ", b = " + b);

        input.close();
    }
}