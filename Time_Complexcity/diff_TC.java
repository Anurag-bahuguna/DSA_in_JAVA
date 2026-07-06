package Time_Complexcity;
import java.util.Scanner;

public class diff_TC {
    public static void main(String[] args) {
    // Time_Complexcity : O(1)   constant 
     //Sum of num from 1 to n.
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        // int ans = n * (n+1)/2 ;
        // System.out.println(ans);

    // Time_Complexcity : O(n)    linear
     //Kadanes algo, N factorial , Nth fibonacci , moores algo.
        // int fact =1;
        // for ( int i=1; i<=n; i++) {
        //     fact *= i;
        // }  
        
        // for (int i=2; i<=n; i++) {
        //     dp[i] = dp[i-1] + dp[i-2];
        // }


    //Time_Complexcity : O(n^2) & O(n^3) 
     // Bubble,selection , insertion sort and patter of nasted loops

    //Time_Complexcity : O(logn)  its is bext after O(1)
     // binary search and BST
    
    //Time_Complexcity : O(nlogn)   
     //sorting , merge & quick sort , Greedy algorithm.
    
    }
}
