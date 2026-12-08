import java.util.Scanner;

public class ReverseArrayInPlace {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("How many elements? ");
        int n = input.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            arr[i] = input.nextInt();
        }

        // Reverse in place using two pointers
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.print("Reversed array: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();

        input.close();
    }
}