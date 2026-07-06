package Array;
import java.util.Scanner;
// Array :
// 1) non-primitive linear ds 
//          defining 1) type[] arrayName = new type[size];
//          defining 2) type arrayName[] = new type[size];
//          defining 3) type[] arrayName = {value1, value2, value3, ...};
//              here new is an keyword , which is used to define space in memory 

public class Array_1 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        int[] marks = new int[3]; // defining an array of size 3
        marks[0] = 10; // assigning values to the array
        marks[1] = 20;
        marks[2] = 30;

        System.out.println(marks); // it give an garbage value

        // System.out.println(marks[0]);
        // System.out.println(marks[1]);
        // System.out.println(marks[2]);

        // Loop to print all elements of the array
        for (int i = 0 ; i < marks.length; i++) {
            System.out.println(marks[i]);
        }



        // taking size of array from user        
        System.out.println("Enter the size of the array: ");
        int size = sc.nextInt();

        int arr[] = new int[size];
        // taking input from user

        System.out.println("Enter the element of array : ");
        for ( int i = 0; i < size; i++) {            
            arr[i] = sc.nextInt();
        }
        // printing the array elements
        System.out.println("the array is : ");
        for( int i =0; i < size; i++) {
            System.out.println(arr[i]);
        }
    }
        // printing the array using for each loop
}
