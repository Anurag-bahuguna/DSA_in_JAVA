package DSA_maths;

import java.util.Scanner;

public class printDigit {
    // Way 1: Print digits in reverse order
    public static void printDigitsReverse(int n) {
        while (n != 0) {
            int digit = n % 10;
            System.out.print(digit + " ");
            n = n / 10;
        }
        System.out.println();
    }

    // Way 2: Count total digits
    public static void countDigits(int n) {
        int count = 0;
        while (n != 0) {
            count++;
            n = n / 10;
        }
        System.out.println("Total digits: " + count);
    }

    // Way 3: Sum of digits
    public static void sumDigits(int n) {
        int sum = 0;
        while (n != 0) {
            int digit = n % 10;
            sum += digit;
            n = n / 10;
        }
        System.out.println("Total sum of digits: " + sum);
    }

    public static void main(String[] args) { // tc O(log n)
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Choose an option:");
        System.out.println("1. Print digits in reverse order");
        System.out.println("2. Count total digits");
        System.out.println("3. Sum of digits");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                printDigitsReverse(n);
                break;
            case 2:
                countDigits(n);
                // Shortcut:
                System.out.println("Shortcut: " + (int) (Math.log10(n) + 1));
                break;
            case 3:
                sumDigits(n);
                break;
            case 4:
                printDigitsReverse(n);
                countDigits(n);
                sumDigits(n);

            default:
                System.out.println("Invalid choice.");
        }
    }
}