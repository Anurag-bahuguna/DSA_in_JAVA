package Array;

public class arr2D_2 {
// Linear Search in a 2D Array


    public static boolean LinearSearch(int[][] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == target) {
                    System.out.println("Element found at: (" + i + ", " + j + ")");
                    return true;
                }
            }
        }
        System.out.println("Element not found.");
        return false;
    }
    public static void main(String[] args) {
        // Declare and initialize a 2D array
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("2D Array Elements:");
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        int target = 8; // Element to search for
        LinearSearch(arr, target);
    }
    
}
