package javapractice.revision2026;

import java.util.HashSet;

public class DuplicateWordHashSet {
    public static void main(String[] args) {
        String str = "Question from java concept of the " +
                "day for java interview programs on " +
                "Strings";
        System.out.println("String"+(hasDuplicate(str)?" contains ":" does not contain ")+"duplicate words");
    }

    private static boolean hasDuplicate(String str) {
        HashSet<String> hashSet = new HashSet<>();
        for(String word : str.split(" ")){
           if(!hashSet.add(word)){
               return true;
           }
        }
        return false;
    }
}
