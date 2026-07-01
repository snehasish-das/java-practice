package javapractice.leetcode.Topic2_Strings;

/**
 * 28. Find the Index of the First Occurrence in a String
 * Easy
 *
 * Given two strings needle and haystack, return the index of the first occurrence of needle in haystack, or -1 if needle is not part of haystack.
 *
 * Example 1:
 *
 * Input: haystack = "sadbutsad", needle = "sad"
 * Output: 0
 * Explanation: "sad" occurs at index 0 and 6.
 * The first occurrence is at index 0, so we return 0.
 * Example 2:
 *
 * Input: haystack = "leetcode", needle = "leeto"
 * Output: -1
 * Explanation: "leeto" did not occur in "leetcode", so we return -1.
 */
public class FirstOccurrenceInString {
    public static void main(String[] args) {
        System.out.println("Output: "+strStr("sadbutsad","sad"));
        System.out.println("Output: "+strStr("abc","c"));
    }

    public static int strStr(String haystack, String needle) {
        for(int i=0; i<=haystack.length()-needle.length(); i++){
            if(haystack.charAt(i) == needle.charAt(0)){
                if(needle.length() == 1){
                    return i;
                }

                if(haystack.substring(i,i+needle.length()).equals(needle)){
                    return i;
                }
            }
        }
        return -1;
    }
}
