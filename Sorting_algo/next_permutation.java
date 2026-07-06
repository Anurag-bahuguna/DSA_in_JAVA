

package Sorting_algo;


class next_Permutation {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int pivot = -1;

        // Step 1: Find the first decreasing element from the right (the pivot)
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // If no such pivot found, the array is in decreasing order (e.g., [3,2,1])
        // In this case, reverse the entire array to get the smallest permutation (e.g., [1,2,3])
        if (pivot == -1) {
            reverse(nums, 0, n - 1);
            return; // Important: exit after reversing the whole array
        }

        // Step 2: Find the smallest element to the right of the pivot that is greater than the pivot
        for (int i = n - 1; i > pivot; i--) {
            if (nums[i] > nums[pivot]) {
                swap(nums, i, pivot); // Swap it with the pivot
                break;
            }
        }

        // Step 3: Reverse the subarray to the right of the pivot
        // This ensures the smallest possible permutation for the right part
        reverse(nums, pivot + 1, n - 1);
    }

    // Helper method to swap two elements in an array
    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Helper method to reverse a subarray
    private void reverse(int[] nums, int start, int end) {
        while (start < end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
}



// OR

class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = -1;
        int n = nums.length; // 'n' is correctly defined here

        // Step 1: Find the pivot
        // Iterate from the second to last element backwards
        // Find the first element (pivot) that is smaller than the element to its right
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] < nums[i + 1]) {
                pivot = i;
                break;
            }
        }

        // Case 1: If no pivot is found (array is in descending order, e.g., [3,2,1])
        // Reverse the entire array to get the smallest possible order (e.g., [1,2,3])
        if (pivot == -1) {
            int start = 0;
            int end = n - 1; // Corrected: changed 'size' to 'n'
            while (start < end) {
                int temp = nums[start]; // Swapping elements
                nums[start] = nums[end];
                nums[end] = temp;

                start++; // Update indices
                end--;
            }
            return; // Important: Exit the method after reversing the whole array
        }

        // Case 2: If a pivot is found
        // Step 2: Find the smallest element to the right of the pivot
        // that is greater than the pivot element
        for (int i = n - 1; i > pivot; i--) {
            if (nums[i] > nums[pivot]) {
                // Swap this found element with the pivot
                int temp = nums[i];
                nums[i] = nums[pivot];
                nums[pivot] = temp;
                break; // Found and swapped, so break
            }
        }

        // Step 3: Reverse the subarray to the right of the pivot
        // This ensures the smallest permutation for the suffix
        int i = pivot + 1;
        int j = n - 1;
        while (i < j) { // Condition should be 'i < j' for correct reversal
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
}


// class Solution {
//     public void nextPermutation(int[] nums) {
//         int pivot = -1;
//         int n = nums.length;
//         for (int i= n-2; i>=0; i--) {
//             if (nums[i] < nums[i+1]) {
//                 pivot = i;
//                 break;
//             }
//         }
//         if(pivot == -1) {            
//             int start = 0 ;
//             int end = n-1;
//             while (start < end) {
//                 int temp = nums[start];   // swapping elements
//                 nums[start] = nums[end];
//                 nums[end] = temp;

//                 start++;   //Updation
//                 end--;
//             }
//             return;            
//         }
//         for (int i = n -1; i > pivot; i--) {
//             if (nums[i] > nums[pivot]){
//                 int temp = nums[i];
//                 nums[i]= nums[pivot] ;
//                 nums[pivot] = temp;
//                 break;
//             }
//         }
//         int i = pivot+1 ; 
//         int j = n-1;
//         while (i<=j) {
//             int temp = nums[i];
//                 nums[i]= nums[j] ;
//                 nums[j] = temp;
//                 i++;
//                 j--;
//         }
//     }
// }