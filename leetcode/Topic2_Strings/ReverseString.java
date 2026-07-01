package javapractice.leetcode.Topic2_Strings;

import java.util.Arrays;

/**
 * 344. Reverse String
 * Easy
 *
 * Write a function that reverses a string. The input string is given as an array of characters s.
 * You must do this by modifying the input array in-place with O(1) extra memory.
 *
 * Example 1:
 *
 * Input: s = ["h","e","l","l","o"]
 * Output: ["o","l","l","e","h"]
 */
public class ReverseString {
    public static void main(String[] args) {
        System.out.println("Output: "+ Arrays.toString(reverseString(new char[]{'h','e','l','l','o'})));
    }
    public static char[] reverseString(char[] s) {
        int mid = s.length/2;
        for(int i=0, j=s.length-1; i<mid && j>=mid; i++,j--){
            char temp = s[i];
            s[i] = s[j];
            s[j] = temp;
        }
        return s;
    }
}
