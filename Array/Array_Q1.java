package Array;
import java.util.Scanner;

public class Array_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int number[] = new int[size];

        for (int i =0; i < size; i++) {
            System.out.print("enter the number " + (i + 1) + ": ");
            number[i]= sc.nextInt();
        }

        // findLargestSmallest(number);
        sc.close();
    }


    //Finding largest / smallest in Array
    public static void findLargestSmallest(int[] number) {
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i =0; i < number.length; i++) {
            if (number[i] > max) {
                max = number[i];                
            }
            if (number[i] < min) {
                min = number[i];
            }
        }

        System.out.println("larger number is: " + max);
        System.out.println("smaller number is: " + min);
    }
}
