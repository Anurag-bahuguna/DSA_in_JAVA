package Array;

public class kadanes_algo {
    // Start and end of Subarrays
    public static void main(String[] args) {
        // int arr[] = {1,2,3,4,5};
        // int n =5;
//Subarrays
        // for(int st=0; st<n; st++) {                 //starting point
        //     for (int end=st; end< n; end++) {       //ending point
        //         for (int i=st; i<=end ; i++) {       
        //             System.out.print(arr[i]);
        //         }   
        //         System.out.print(" ");             
        //     }
        //     System.out.println();
        // }                                           //its time complexcity is O(n^3)    


//Maximum Subarray Sum by brute force 

        // int n = 5;
        // int arr[] = {3,-4,5,4,-1,7,-8};

        // int maxSum = Integer.MIN_VALUE;

        // for(int st=0; st<n; st++) { 
        //     int current_Sum =0;                
        //     for (int end=st; end< n; end++) {       
        //         current_Sum += arr[end];
        //         maxSum = Math.max(current_Sum, maxSum);
        //     }
        //     System.out.println();
        // }
        // System.out.println("Maximum Subarray Sum:" + maxSum);

                // its time complexcity is O(n^2)

//kadanes_algo
        
        
        int n = 5;
        int arr[] = {3,-4,5,4,-1,7,-8};

        int maxSum = Integer.MIN_VALUE;     // - infinite
        int current_Sum = 0;

//it gives wrong         // for (int i=0; i<n; i++) {
        //     current_Sum += arr[i];
        //     maxSum = Math.max(maxSum,current_Sum);
            
        //     if (current_Sum < 0) {
        //         current_Sum = 0;        // Reset current_Sum to zero
        //     }            
        // }

// working
        for ( int val : arr) {
            current_Sum += val ;
            maxSum = Math.max(maxSum,current_Sum);
            
            if (current_Sum < 0) {
                current_Sum = 0;        // Reset current_Sum to zero
            }
        }
        System.out.println(maxSum);


    }
}
