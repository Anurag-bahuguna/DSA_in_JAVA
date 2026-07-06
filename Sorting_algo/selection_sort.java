package Sorting_algo;

public class selection_sort {

    public static void selectionSort(int  arr[],int  n) {
        for (int i=0; i<n-1; i++) {
            int smallestIdx = i; //unsorted part starting 8 6 2 1
            System.out.println();
            for (int j=i+1; j<n; j++) {     //6 2 1 5, 215,15,5     to find smallestIdx 
                if (arr[j] < arr[smallestIdx]) {
                        smallestIdx = j;  //smallestIdx : 8=>6
                }
            }
            int temp = arr[i];
            arr[i] = arr[smallestIdx];
            arr[smallestIdx] = temp;
        }
    }
    public static void main(String[] args) {
        int arr[] = {8,6,2,1,5};
        int n = arr.length;        
        selectionSort(arr, n);

        for (int i=0; i<n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
