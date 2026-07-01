package javapractice.my.practice;

import java.util.Collections;

//Write a java program to count the number of occurrences of each character in a string
public class UniqueCharsInString {
    public static void main(String[] args){
        String str = "DuplicateCharacters";
        System.out.println("Unique chars: "+uniqueChars(str));
    }

    private static String uniqueChars(String str) {
        String uniqueChars= String.valueOf(str.charAt(0));
        for (int i=1; i<str.length(); i++){
            if(!uniqueChars.contains(String.valueOf(str.charAt(i)))){
                uniqueChars+=String.valueOf(str.charAt(i));
            }
        }
        return uniqueChars;
    }
}
