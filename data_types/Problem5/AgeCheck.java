import java.util.Scanner;

public class AgeCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Ternary operator: condition ? valueIfTrue : valueIfFalse
        String status = (age >= 18) ? "adult" : "minor";

        System.out.println("Status: " + status);

        input.close();
    }
}