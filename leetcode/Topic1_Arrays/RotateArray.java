package javapractice.leetcode.Topic1_Arrays;

import java.util.Arrays;

/**
 * 189. Rotate Array
 * Medium
 *
 * Given an integer array nums, rotate the array to the right by k steps, where k is non-negative.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,4,5,6,7], k = 3
 * Output: [5,6,7,1,2,3,4]
 * Explanation:
 * rotate 1 steps to the right: [7,1,2,3,4,5,6]
 * rotate 2 steps to the right: [6,7,1,2,3,4,5]
 * rotate 3 steps to the right: [5,6,7,1,2,3,4]
 */
public class RotateArray {
    public static void main(String[] args) {
        System.out.println("Output:"+rotate(new int[]{1,2,3,4,5,6,7}, 3));
    }

    public static String rotate(int[] nums, int k) {
        k = k%nums.length;

        nums = reverse(nums,0,nums.length-1);
        nums = reverse(nums,0,k-1);
        nums = reverse(nums,k,nums.length-1);
        return Arrays.toString(nums);
    }

    public static int[] reverse(int[] nums, int start, int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        return nums;
    }
}
