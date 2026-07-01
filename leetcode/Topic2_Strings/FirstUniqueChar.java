package javapractice.leetcode.Topic2_Strings;

import java.util.HashMap;

/**
 * 387. First Unique Character in a String
 * Easy
 *
 * Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.
 *
 * Example 1:
 *
 * Input: s = "leetcode"
 * Output: 0
 * Example 2:
 *
 * Input: s = "loveleetcode"
 * Output: 2
 */
public class FirstUniqueChar {
    public static void main(String[] args) {
        System.out.println("Output using HashMap:"+firstUniqChar("ddddccbba"));
    }
    public static int firstUniqChar(String s) {
        char uniqueChar;
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                map.put(c,map.get(c)+1);
            }else{
                map.put(c,1);
            }
        }

        for(int i=0; i<s.length(); i++){
            if(map.get(s.charAt(i)) == 1){
                return i+1;
            }
        }

        return -1;
    }
}
