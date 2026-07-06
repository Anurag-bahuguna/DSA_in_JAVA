package Sorting_algo;

public class insertion_sort {
    public static void insertionSort(int  arr[],int  n) {
        for (int i = 1; i < n; i++) {
            int curr = arr[i];
            int prev = i-1;     //let it is an sorted elements
            while (prev >= 0 && arr[prev] > curr) {     //for descending > => <
                arr[prev+1] = arr[prev];
                prev --;
            }
            arr[prev+1] = curr; // place the curr el in its correct posi
        }
    }
    public static void main(String[] args) {
        int arr[] = {8,6,2,1,5};
        int n = arr.length;        
        insertionSort(arr, n);

        for (int i=0; i<n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
