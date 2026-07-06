package Array;
import java.util.Collections;
import java.util.Vector;

public class pairSum_algo {  
//1.  brute force approach   { in this elements are pre - sorted , }
    // public static void main(String[] args) {
    //     Vector<Integer> nums = new Vector<Integer>();        // original vector 
    //     nums.add(2);
    //     nums.add(7);
    //     nums.add(11);
    //     nums.add(15);

    //     int target = 13;        
    //     Vector<Integer> ans = pairSum(nums, target);
    //     System.out.println(ans);

    // } 

    // static Vector<Integer> pairSum(Vector<Integer> nums, int target) {
    //     Vector<Integer> ans = new Vector<Integer>();         // another vector whch stores index
    //     int n = nums.size();

    //     for (int i=0; i<n; i++) {
    //         for (int j = i+1; j<n; j++) {
    //             if (nums.get(i) + nums.get(j) == target) {
    //                 ans.add(i);
    //                 ans.add(j);
    //                 return ans;
                    
    //             }
    //         }
    //     }    
    //     return ans;
    // }


//2.
        public static void main(String[] args) {
        Vector<Integer> nums = new Vector<Integer>();
        nums.add(2);
        nums.add(7);
        nums.add(11);
        nums.add(15);

        int target = 13;        
        Vector<Integer> ans = pairSum(nums, target);
        System.out.println(ans);

    } 

    static Vector<Integer> pairSum(Vector<Integer> nums, int target) {
        Vector<Integer> ans = new Vector<Integer>();
        int n = nums.size();
        int i =0, j=n-1;

        while (i<j) {
            int pairSum = nums.get(i) + nums.get(j);
            if(pairSum > target) {
                j--;
            } else if (pairSum < target) {
                i++;
            } else {
                ans.add(i);
                ans.add(j);
                return ans;
            }
        }
        return ans;
    }    

    // public static void main(String[] args) {
    //     int i = 0;
    //     int n =6;
        
    // }
}


