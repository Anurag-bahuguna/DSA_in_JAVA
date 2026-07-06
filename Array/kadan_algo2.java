package Array;

public class kadan_algo2 {
    public static void main(String[] args) {
        int nums[] = {-2,1,-3,4,-1,2,1,-5,4};
        int result = maxSubArray(nums);
        System.out.println(result);

    }

    public static int maxSubArray(int[] nums) {
        int maxSum = Integer.MIN_VALUE;
        int currSum  = 0;

        for ( int val : nums) {             // for each loop
            currSum += val;
            maxSum = Math.max(currSum,maxSum);

            if (currSum < 0) {
                currSum = 0;
            }
        }
        return maxSum;
    }
}
