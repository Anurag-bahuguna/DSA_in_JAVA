package Array;
import java.util.Scanner;

public class EX_2 {
    public static void main(String[] args) {
        // //Take an array of names as input from the user and print them on the screen
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the number of names you want to input: ");
        // int size = sc.nextInt();

        // String names[] = new String[size];
        // //input
        // System.out.println("Enter the names: ");
        // for (int i = 0; i < size; i++) {
        //     names[i] = sc.nextLine();
        // }
        // //printing the names
        // System.out.println("The names are: ");
        // for (int i = 0; i < names.length; i++) {
        //     System.out.println("Name " + (i + 1) + ": " + names[i]);
        // }

        // sc.close();



        // Find the maximum & minimum number in an array of integers. 
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter the size of the array: ");
        // int size = sc.nextInt();

        // int number[] = new int[size];

        // for (int i =0; i < size; i++) {
        //     System.out.println("enter the number " + (i + 1) + ": ");
        //     number[i]= sc.nextInt();
        // }

        // int max = Integer.MAX_VALUE;
        // int min = Integer.MIN_VALUE;

        // for (int i =0; i < number.length; i++) {
        //     if (number[i] > max) {
        //         max = number[i];                
        //     }
        //     if (number[i] < min) {
        //         min = number[i];
        //     }
        // }

        // System.out.println("larger number is: " + max);
        // System.out.println("smaller number is: " + min);
        // sc.close();


        //Take an array of numbers as input and check if it is an array sorted in ascending order.
            // Eg : { 1, 2, 4, 7 } is sorted in ascending order.
            //        {3, 4, 6, 2} is not sorted in ascending order.



        //
        int arr[] = {5,15,22,1,-15,24};
        int size = 6;

        int smaller = Integer.MAX_VALUE;        // +infinite 
        int larger = Integer.MIN_VALUE;         // - infinite

        for( int i=0; i < size; i++) {
            if (arr[i] < smaller) {     // compare 
                smaller = arr[i] ;      // updation of smallest values
            } 
            if (arr[i] > larger) {
                larger = arr[i] ;       // updation of largest values
            }
        }
        System.out.println(smaller);
        System.out.println(larger);
        // wap for the above program but give the index number of smaller and larger num.
        // wap to calculate sum of all values of array
    }
}


//https://docs.google.com/document/d/1AJgDc-EdunSKVhW1fujsaZS5JfxSgzFiDlfg35ewhIA/edit?tab=t.0