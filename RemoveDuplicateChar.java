package javapractice;

import java.util.LinkedHashSet;

public class RemoveDuplicateChar {
    public static void main(String[] args) {
        String str = "Apple";
        LinkedHashSet<Character> hs = new LinkedHashSet<>();

        for(Character c : str.toCharArray()){
            hs.add(c);
        }

        System.out.println(hs);
    }
}
