package javapractice.interviews;

import java.util.HashSet;

/**
 * Given an unsorted array of size n. Array elements are in the range of 1 to n.
 * One number from set {1, 2, …n} is missing and one number occurs twice in the array.
 * Find these two numbers.
 *
 * Input: arr[] = {4, 3, 6, 2, 1, 1}
 * Output: Missing = 5, Repeating = 1
 */
public class MissingNumberZ {
    public static void main(String[] args) {
        int[] arr = {4, 3, 6, 2, 1, 1};
        HashSet<Integer> nums = new HashSet<>();
        int repeatingNum = arr[0];
        int count = 0;
        int totalCount=0;
        //int index = 1;

        for(int i=0; i<arr.length; i++){
            totalCount+= i+1;
            if(!nums.add(arr[i])){
                repeatingNum = arr[i];
                //totalCount -= arr[i];
            }else{
                count+= arr[i];
            }
            //index++;
            //System.out.println("Total : "+totalCount+", count: "+count);
        }

        System.out.println("Missing num : "+(totalCount-count)+", Repeating num: "+repeatingNum);
    }
}
