package javapractice.leetcode.Topic1_Arrays;

import java.util.Arrays;

public class RemoveDuplicateFromSortedArray {
    public static void main(String[] args) {
        int[] nums = new int[]{0,0,1,1,1,2,2,3,3,4};
        System.out.println("Size : "+removeDuplicates(nums)+"\nSorted nums : "+ Arrays.toString(nums));
    }

    public static int removeDuplicates(int[] nums) {
        int nextIndex = 0;

        for(int i=1; i<nums.length; i++){
            if(nums[nextIndex] != nums[i]){
                nums[nextIndex+1] = nums[i];
                nextIndex++;
            }
        }
        return nextIndex+1;
    }
}
