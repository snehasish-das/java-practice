package javapractice.leetcode.Topic1_Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/**
 * 350. Intersection of Two Arrays II
 * Easy
 * Topics
 * Companies
 * Given two integer arrays nums1 and nums2, return an array of their intersection. Each element in the result must appear
 * as many times as it shows in both arrays and you may return the result in any order.
 *
 *
 *
 * Example 1:
 *
 * Input: nums1 = [1,2,2,1], nums2 = [2,2]
 * Output: [2,2]
 */
public class IntersectionOfArrays {
    public static void main(String[] args) {
        System.out.println("Output: "+ Arrays.toString(intersect(new int[]{1,2,2,1}, new int[]{2,2})));
    }
    public static int[] intersect(int[] nums1, int[] nums2) {
        HashMap<Integer,Integer> hm = new HashMap();
        ArrayList<Integer> al = new ArrayList();

        //Add all numbers from first array to map
        for(int i=0; i<nums1.length; i++){
            if(hm.containsKey(nums1[i])){
                hm.put(nums1[i],hm.get(nums1[i])+1);
            }
            else{
                hm.put(nums1[i],1);
            }
        }

        //Match the elements of second array with first array
        for(int i=0; i<nums2.length; i++){
            if(hm.containsKey(nums2[i])){
                al.add(nums2[i]);
                int frequency = hm.get(nums2[i]);
                if(frequency>1){
                    hm.put(nums2[i], frequency-1);
                }
                else{
                    hm.remove(nums2[i]);
                }
            }
        }
        int[] result = new int[al.size()];

        for(int i=0; i<al.size(); i++){
            result[i] = al.get(i);
        }
        return result;
    }
}
