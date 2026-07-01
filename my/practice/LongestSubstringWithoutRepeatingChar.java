/**
 * Reference https://www.baeldung.com/java-longest-substring-without-repeated-characters
  */

package javapractice.my.practice;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

//Java Program To Find the longest substring without repeating characters
public class LongestSubstringWithoutRepeatingChar {
    public static void main(String[] sd){
        String str = "javapractice";

        //using brute force with HashSet
        String finalStr=bruteForceApproach(str);
        System.out.println("Longest Substr from brute force:"+finalStr);

        //optimized approach
        finalStr = optimizedApproach(str);
        System.out.println("Longest Substr from optimized approach:"+finalStr);
    }

    private static String optimizedApproach(String input) {
        Map<Character, Integer> visited = new HashMap<>();
        String output = "";
        int  start = 0;
        for (int end = 0; end < input.length(); end++) {
            char currChar = input.charAt(end);

            //check if the character is already visited, if yes then re-initialize start
            if (visited.containsKey(currChar)) {
                start = Math.max(visited.get(currChar)+1, start);
            }

            //check the length of the prior longest substring with current
            if (output.length() < end - start + 1) {
                output = input.substring(start, end + 1);
            }
            visited.put(currChar, end);
        }
        return output;
    }

    private static String bruteForceApproach(String input) {
        String output = "";
        for (int start = 0; start < input.length(); start++) {
            Set<Character> visited = new HashSet<>();
            int end = start;
            for (; end < input.length(); end++) {
                char currChar = input.charAt(end);
                if (visited.contains(currChar)) {
                    break;
                } else {
                    visited.add(currChar);
                }
            }
            if (output.length() < end - start + 1) {
                output = input.substring(start, end);
            }
        }
        return output;
    }
}
