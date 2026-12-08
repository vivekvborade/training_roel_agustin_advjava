import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = input.nextDouble();

        System.out.print("Enter annual interest rate (%): ");
        double rate = input.nextDouble();

        System.out.print("Enter time in years: ");
        double years = input.nextDouble();

        double interest = (principal * rate * years) / 100.0;
        double total = principal + interest;

        System.out.println("Simple Interest: " + interest);
        System.out.println("Total Amount: " + total);

        input.close();
    }
}