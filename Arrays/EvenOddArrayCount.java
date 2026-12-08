import java.util.Scanner;

public class EvenOddArrayCount {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many elements? ");
        int n = input.nextInt();

        int[] arr = new int[n];
        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        for (int num : arr) {
            if (num % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }

        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);

        input.close();
    }
}