package Array;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import java.util.*;

public class Searching_algorithm_1 {

    // public static int LinearSearch(int arr[]) {
    //     int size = 5;
    //     int target = 8;
    //     for (int i=0; i < size; i++) {
    //         if (arr[i] == target) {
    //             return i;                                     //another way is to use break
    //         }
    //     }
    //     return -1; // return -1 if target not found or invaild value
    // }
    // public static void main(String[] args) {
    //     int arr[] = {2,6,7,8,4};    

    //     int ans = LinearSearch(arr);
    //     System.out.println(ans);

    // }

    // Reversing Array
    // public static void Reverse_Array(int arr[],int size) {        
    //     int start = 0 , end = size-1;
    //     while (start < end) {
    //         int temp = arr[start];   // swapping elements
    //         arr[start] = arr[end];
    //         arr[end] = temp;

    //         start++;   //Updation
    //         end--;

    //     }
    // }

    // public static void main(String[] args) {
    //     int arr[] = {2,6,8,4};    
    //     int size = 4;
        
    //     Reverse_Array(arr,size);
        
    //     //printing Array
    //     for ( int i=0; i <size; i++ ) {
    //         System.out.print(arr[i] + " ");
    //     }

    // }

    //Binary Searching Algorithm.

    // public static int BinarySearch(int[] arr, int target) {
    //     int n = arr.length;
    //     int st = arr[0];
    //     int end = n - 1;

    //     while (st <= end) {
    //         // int mid = (st + end)/ 2; // OR 
    //         int mid = (st +(end-st)/2);

    //         if (target > arr[mid]) {
    //             st = mid + 1;//tar in 2nd half
    //         }
    //         else if (target < arr[mid]) {
    //             end = mid - 1; // tar in 1st half of Array
    //         }
    //         else {
    //             // target = mid ;
                
    //             return mid;
    //         }
    //     }

    // return -1;
    // }
    // public static void main(String[] args) {
    //     int arr[] = {-1,0,3,4,5,9,12};
    //     int target = 0;

    //     int result = BinarySearch(arr , target);
    //     System.out.println(result);
    // }

   
    public static void main(String[] args) {
        Integer[] numbers = {1, 2, 3, 4, 5};
        List<Integer> list = Arrays.asList(numbers);
        Collections.reverse(list);
        System.out.println("Reversed array: " + Arrays.toString(numbers)); // Output: [5, 4, 3, 2, 1]

        String[] words = {"apple", "banana", "cherry"};
        List<String> wordList = Arrays.asList(words);
        Collections.reverse(wordList);
        System.out.println("Reversed array: " + Arrays.toString(words)); // Output: [cherry, banana, apple]
    }
    
}
