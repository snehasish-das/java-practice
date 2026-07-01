package javapractice.leetcode.Topic1_Arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
 * You may assume that each input would have exactly one solution, and you may not use the same element twice.
 * You can return the answer in any order.
 */

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = new int[]{2,7,11,15};
        int target = 9;

        System.out.println("Indices : "+Arrays.toString(twoSum(nums,target)));
    }

    public static int[] twoSum(int[] nums, int target) {
        if(nums.length<2){
            return new int[]{-1};
        }

        Map<Integer,Integer> numMap = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int temp = target - nums[i];
            if(numMap.keySet().contains(temp)){
                return new int []{i,numMap.get(temp)};
            }
            else{
                numMap.put(nums[i],i);
            }
        }
        return new int[]{-1};
    }
}
