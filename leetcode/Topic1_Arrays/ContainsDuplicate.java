package javapractice.leetcode.Topic1_Arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * 217. Contains Duplicate
 * Easy
 *
 * Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
 *
 * Example 1:
 *
 * Input: nums = [1,2,3,1]
 * Output: true
 */
public class ContainsDuplicate {
    public static void main(String[] args) {
        System.out.println("Output: "+containsDuplicate(new int[]{1,2,3,1}));
    }
    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> hs = new HashSet();
        for(int i=0; i<nums.length; i++){
            if(!hs.add(nums[i])){
                return true;
            }
        }
        return false;
    }
}
