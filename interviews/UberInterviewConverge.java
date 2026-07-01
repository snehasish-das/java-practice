package javapractice.interviews;

import java.util.Arrays;
import java.util.HashSet;

/**
 * A jump means adding or subtracting 1.
 * “Converge” means all the elements get to the same value.
 * Given an integer array, find if all the elements could converge with 1 jump (or less) and return the converge value.
 *
 * input elements could be numbers between 0 and 9 inclusive
 * 9 plus 1, gives you 0
 * 0 minus 1, gives you 9
 */
public class UberInterviewConverge {
    public static void main(String[] args) {
        int[] arr = {1, 0, 9, 9, 1, 1, 0};
        int result = findConvergePoint(arr);
        System.out.println(result);
    }

    public static int findConvergePoint(int[] arr) {
        Arrays.sort(arr);
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        arr = new int[set.size()];
        int index = 0;
        for (int num : set) {
            arr[index++] = num;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[arr.length - 1] - arr[0] <= 2) {
                return (arr[arr.length - 1] + arr[0]) / 2 % 10;
            }
            int firstElement = arr[0];
            for (int j = 1; j < arr.length; j++) {
                arr[j - 1] = arr[j];
            }
            arr[arr.length - 1] = firstElement + 10;
        }
        return -1;
    }
}
