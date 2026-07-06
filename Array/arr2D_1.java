package Array;
import java.util.Scanner;
                                    // 2D Array 
                                    // were each cell size = type of array
                                    // memory consumption of our matrix/array = (number of rows * number of columns) * data type size
                                    // declaration of 2D array
                                    //    // type[][] arrayName = new type[rows][columns];

public class arr2D_1 {
    public static void main(String[] args) {
        // Scanner sc = new Scanner(System.in);
        // System.out.println("enter the number of rows and columns for the 2D array: ");
        // int row = sc.nextInt();
        // int col =sc.nextInt();

        // int arr[][] = new int[row][col];  

        // System.out.println("enter the elements of the 2D array: ");
        // for (int i = 0; i <row; i++) {
        //     for (int j =0; j < col; j++) {
        //         arr[i][j] = sc.nextInt();
        //     }
        // }

        // System.out.println("the 2D array is: ");
        // for (int i = 0; i < row; i++) {
        //     for (int j = 0; j < col; j++) {
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println(); // to move to the next line after each row
        // }



        // Take an matrix as input from the user . Search for a given number x and print the indices at which it occurs.
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number of rows and columns for the 2D array: ");
        int row = sc.nextInt();
        int col =sc.nextInt();

        int arr[][] = new int[row][col];  

        System.out.println("enter the elements of the 2D array: ");
        for (int i = 0; i <row; i++) {
            for (int j =0; j < col; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("enter the number to search in the 2D array: ");
        int x = sc.nextInt();

        for (int i = 0; i <row; i++) {
            for (int j= 0; j < col; j++) {
                if (arr[i][j] == x) {
                    System.out.println("Number " + x + " found at index: (" + i + ", " + j + ")");
                }
            }
        }

    }
}
