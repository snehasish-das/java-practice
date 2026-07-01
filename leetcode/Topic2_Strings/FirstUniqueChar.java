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
        System.out.println("Output using HashMap:"+firstUniqChar("vddevdccbba"));
        System.out.println("Output using ASCII:"+firstUniqUsingAscii("vddevdccbba"));
        System.out.println("Output using Single Loop:"+firstUniqCharUsingSingleLoop("vddevdccbba"));
    }

    public static char firstUniqChar(String s) {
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
                return s.charAt(i);
            }
        }

        return '_';
    }

    public static char firstUniqUsingAscii(String str){
        int[] charCounts = new int[26];
        for(int i = 0; i<str.length(); i++){
            int index = str.charAt(i)-'a';
            charCounts[index]++;
        }

        for(int i = 0; i<str.length(); i++) {
            int index = str.charAt(i)-'a';
            if(charCounts[index] < 2){
                return str.charAt(i);
            }
        }
        return '_';
    }

    public static char firstUniqCharUsingSingleLoop(String s){
        for(int i=0; i<s.length(); i++){
            if(s.indexOf(s.charAt(i)) == s.lastIndexOf(s.charAt(i))){
                return s.charAt(i);
            }
        }
        return '_';
    }
}
