package javapractice.my.practice;

import java.util.HashMap;
import java.util.Map;

/** given a string find the first character with the second highest occurrence
 *  e.g. aabcaabdbcce : a-4, b-3, c-3, d-1, e-1
 *  output : b
  */
public class MapMethods {
    public static void main(String[] args) {
        String str = "aabcaabdbcce";
        //String str = "aacbaacdcbbe";
        System.out.println(getOutput(str));
    }

    private static char getOutput(String str) {
        if(str.length()< 0){
            return '-';
        }
        Map<Character,Integer> map = new HashMap<>();
        int max = 0, secondMax=0;
        char secondMaxChar='-';

        for(int i=0; i<str.length(); i++){
            char currChar = str.charAt(i);
            int currValue;
            if(map.containsKey(currChar)){
                currValue = map.get((currChar))+1;
                map.put(currChar,currValue);
            }else{
                currValue = 1;
                map.put(currChar,currValue);
            }
            //System.out.println("CurrChar : "+currChar+", CurrValue : "+currValue+", max : "+max+", secondMax : "+secondMax+", maxChar : "+maxChar+", secondMaxChar : "+secondMaxChar);
            if(currValue > secondMax){
                if(currValue>max) {
                    max = currValue;

                }else{
                    secondMaxChar = currChar;
                    secondMax = currValue;
                }
            }
        }
        return secondMaxChar;
    }
}
