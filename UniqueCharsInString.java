package javapractice;

import java.util.Collections;

//Write a java program to count the number of occurrences of each character in a string
public class UniqueCharsInString {
    public static void main(String[] args){
        String str = "DuplicateCharacters";
        char[] charArr = new char[str.length()];
        int lastIndex=0;
        
        for(int i=0; i<str.length(); i++){
            boolean isCharExists=false;
            for(int j=0;j<charArr.length;j++) {
                if(charArr[j] == str.charAt(i)) {
                    //System.out.println("Char
                    // "+charArr[j]+" exists");
                    isCharExists = true;
                }
            }
            if(!isCharExists) {
                charArr[lastIndex] = str.charAt(i);
                lastIndex++;
            }
        }
        for(int j=0;j<charArr.length;j++) {
            System.out.print(charArr[j]);
        }
    }
}
