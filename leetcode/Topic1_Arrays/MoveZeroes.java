package javapractice.leetcode.Topic1_Arrays;

import java.util.Arrays;

/**
 * 283. Move Zeroes
 * Easy
 *
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
 * Note that you must do this in-place without making a copy of the array.
 *
 * Example 1:
 *
 * Input: nums = [0,1,0,3,12]
 * Output: [1,3,12,0,0]
 */

public class MoveZeroes {
    public static void main(String[] args) {
        System.out.println("Output: "+ Arrays.toString(moveZeroes(new int[]{0,1,0,3,12})));
    }
    public static int[] moveZeroes(int[] nums) {
        if(nums.length<2){
            return nums;
        }

        int z=0, n=1;

        while(n<nums.length){
            if(nums[z]!=0){
                z++;
                n++;
            }else if(nums[n] == 0){
                n++;
            }
            else{
                int temp = nums[z];
                nums[z] = nums[n];
                nums[n] = temp;
            }
        }
        return nums;
    }
}
