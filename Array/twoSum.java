package Array;

import java.lang.reflect.Array;
import java.util.Arrays;

// Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
// You may assume that each input would have exactly one solution, and you may not use the same element twice.
// You can return the answer in any order.

// Example 1:

// Input: nums = [2,7,11,15], target = 9
// Output: [0,1]
// Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

// Example 2:
// Input: nums = [3,2,4], target = 6
// Output: [1,2]

// Example 3:
// Input: nums = [3,3], target = 6
// Output: [0,1]

public class twoSum {
    // public static void main(String[] args) {
    // int nums[] = {2,7,11,15};

    // int target = 13;
    // int[] ans = pairSum(nums, target);
    // System.out.println("[" + ans[0] + "," + ans[1] + "]");

    // }

    // public static int[] pairSum(int[] nums, int target) {
    // int n = nums.length;
    // for (int i = 0; i < n; i++) {
    // for (int j = i + 1; j < n; j++) {
    // if (nums[i] + nums[j] == target) {
    // return new int[]{i, j};
    // }
    // }
    // }
    // return new int[]{-1, -1}; // Return -1, -1 if no pair found
    // }

    // Loop through each element (i):
    // The outer loop picks the first number.
    // Loop through the next elements (j):
    // The inner loop picks the second number, always after i (so you don’t use the
    // same element twice).
    // Check the sum:
    // If nums[i] + nums[j] equals the target, return their indices as an array.
    // No pair found:
    // If no such pair exists, return {-1, -1}

    // Majority Element
    // 1. brute force algo
    public static void main(String[] args) {
        int nums[] = { 1, 2, 2, 1, 1 };
        int ans = majorityElement(nums);
        System.out.println(ans);
    }

    public static int majorityElement(int[] nums) {
        int n = nums.length;
        for (int val : nums) {
            int freq = 0;
            for (int ele : nums) {
                if (ele == val) {
                    freq++;
                    System.out.println(freq);
                }
            }
            if (freq > n / 2) {
                return val;
            }
        }
        return -1;
    }

    // //2. optimus
    // public static void main(String[] args) {
    // int nums[] = { 1, 2, 2, 1, 1 };
    // int ans = majorityElement(nums);
    // System.out.println(ans);
    // }

    // public static int majorityElement(int[] nums) {
    // Arrays.sort(nums);
    // int n = nums.length;
    // int freq = 1; // Start from 1
    // int ans = nums[0];

    // for (int i = 1; i < n; i++) {
    // if (nums[i] == nums[i - 1]) {
    // freq++;
    // } else {
    // freq = 1;
    // ans = nums[i];
    // }
    // if (freq > n / 2) {
    // return nums[i];
    // }
    // }
    // return ans;
    // }

    // 3. moores
    // public static int majorityElement( int[]nums) {
    // int freq = 0;
    // int ans = 0;
    // int n = nums.length;
    // for(int i = 0;i<n;i++){
    //     if (freq == 0) {
    //         ans = nums[i];
    //     }
    //     if (ans == nums[i]) {
    //         freq++;
    //     } else {
    //         freq--;
    //     }
    // }
    // return ans;
    // }

}
