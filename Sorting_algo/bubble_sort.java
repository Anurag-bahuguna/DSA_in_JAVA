package Sorting_algo;
import java.util.*;


public class bubble_sort {

    public static void bubbleSort(int arr[],int n) {
        for (int i=0; i<n; i++) {
            boolean isSwap = false;

            for (int j=0; j<n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;

                    isSwap = true;
                }
            }
            if(!isSwap) { //arr i s already sorted
                return;
            }
        }
    }

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the size :");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("enter the elements of array: ");
        for (int i=0; i<n; i++) {
            arr[i] = sc.nextInt();
        }

        bubbleSort(arr, n);

        for (int i=0; i<n; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}