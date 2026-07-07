package javapractice.revision2026;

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
        int[] nums = new int[]{15,7,11,2};
        int target = 9;

        System.out.println("Indices : "+ Arrays.toString(twoSum(nums,target)));
    }

    private static int[] twoSum(int arr[], int target){
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<arr.length; i++){
            int temp = target - arr[i];
            if(map.keySet().contains(temp)){
                return new int[]{i, map.get(temp)};
            }else{
                map.put(arr[i], i);
            }
        }
        return new int[]{-1,-1};
    }
}
