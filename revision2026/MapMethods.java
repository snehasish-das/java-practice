package javapractice.revision2026;

import java.util.HashMap;
import java.util.Map;

/** given a string find the first character with the second highest occurrence
 *  e.g. aabcaabdbcce : a-4, b-3, c-3, d-1, e-1
 *  output : b
 */

public class MapMethods {
    public static void main(String[] args) {
        String str = "aabcaabdbcce";
        int max=0, secondMax = 0;
        char secondMaxChar = '-';

        Map<Character, Integer> map = new HashMap<>();
        for (int i=0; i<str.length(); i++){
            char currChar = str.charAt(i);
            if(map.containsKey(currChar)){
                int currValue = map.get(currChar)+1;
                if (currValue>secondMax){
                    if(currValue>max){
                        max = currValue;
                    }else{
                        secondMaxChar = currChar;
                        secondMax = currValue;
                    }
                }
                map.put(currChar,currValue);
            }else{
                map.put(currChar,1);
            }
        }

        System.out.println("Char '"+secondMaxChar+"' occurs "+secondMax+" times in '"+str+"'");
    }
}
