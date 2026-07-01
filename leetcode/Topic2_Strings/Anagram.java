package javapractice.leetcode.Topic2_Strings;

/**
 * 242. Valid Anagram
 * Solved
 * Easy
 *
 * Given two strings s and t, return true if t is an anagram of s, and false otherwise.
 * An Anagram is a word or phrase formed by rearranging the letters of a different word or phrase, typically using all the original letters exactly once.
 *
 * Example 1:
 *
 * Input: s = "anagram", t = "nagaram"
 * Output: true
 * Example 2:
 *
 * Input: s = "rat", t = "car"
 * Output: false
 */
public class Anagram {
    public static void main(String[] args) {
        String s1 = "anagram", s2="nagaram";
        System.out.println("String '"+s1+"' and '"+s2+"' are "+(isAnagram(s1,s2)?"anagrams":"not anagrams"));
    }

    /**
     * ASCII of 'a' is 97, so if the encountered char is a it becomes 97-97=0
     * This results in an array representing index 0->a, 1->b so on and so forth
     *
     * Now storing the adding the count of 'a' in s1 and subtracting the count of 'a' in s2 in charCounts array
     * If the strings are anagram, every char count should be 0 else its not.
     *
     * @param s
     * @param t
     * @return
     */
    public static boolean isAnagram(String s, String t) {
        int[] charCounts = new int[26];
        if(s.length() != t.length()){
            return false;
        }

        for(int i=0; i<s.length(); i++){
            charCounts[s.charAt(i) - 'a']++;
            charCounts[t.charAt(i) - 'a']--;
        }

        for(int i=0; i<charCounts.length; i++){
            if(charCounts[i] != 0){
                return false;
            }
        }
        return true;
    }

    public static boolean isAnagramUsingReplace(String s, String t) {
        s = s.toLowerCase().replace(" ","");
        t = t.toLowerCase().replace(" ","");

        if(s.length() != t.length()){
            return false;
        }

        for(int i=0; i<s.length(); i++){
            char currChar = s.charAt(i);
            if(t.indexOf(currChar) > -1){
                t = t.substring(0,t.indexOf(currChar)) + t.substring(t.indexOf(currChar)+1);
            }else{
                return false;
            }
        }
        return true;
    }
}
