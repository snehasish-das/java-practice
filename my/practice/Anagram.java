package javapractice.my.practice;

import java.util.Arrays;

//Write a java program to check whether two strings are anagram or not
public class Anagram {
    public static void main (String[] args){
        String str1 = "Mother in law";
        String str2 = "Hitler Woman";

        //Using Arrays.sort
        if(isAnagramViaArrays(str1, str2)){
            System.out.println("String \""+str1+"\" and " +
                    "\""+str2+"\" are anagrams");
        }
        else {
            System.out.println("String \""+str1+"\" and " +
                    "\""+str2+"\" are not anagrams");
        }

        //Using custom method
        if(isAnagram(str1,str2)){
            System.out.println("String \""+str1+"\" and " +
                    "\""+str2+"\" are anagrams");
        }
        else {
            System.out.println("String \""+str1+"\" and " +
                    "\""+str2+"\" are not anagrams");
        }
    }

    private static boolean isAnagram(String str1, String str2) {
        char[] str1Arr =
                str1.replaceAll(" ","").toLowerCase().toCharArray();
        char[] str2Arr =
                str2.replaceAll(" ","").toLowerCase().toCharArray();

        if(str1Arr.length!=str2Arr.length) {
            System.out.println("Length of "+str1+" is not " +
                    "equal to length of "+str2);
            return false;
        } else{
            for(int i=0; i<str1Arr.length; i++){
                int index = str2.toLowerCase().indexOf(str1Arr[i]);
                if(index > -1){
                    //reinitializing str2 without the matching char
                    str2 = str2.substring(0,index)+str2.substring(index+1,str2.length());
                }
                else {
                    //System.out.println("Char "+str1Arr[i]+" is not available");
                    return false;
                }
            }
        }
        return true;
    }

    private static boolean isAnagramViaArrays(String str1,
                                  String str2) {
        //Using Arrays
        char[] str1Arr =
                str1.replaceAll(" ","").toLowerCase().toCharArray();
        char[] str2Arr =
                str2.replaceAll(" ","").toLowerCase().toCharArray();

        Arrays.sort(str1Arr);
        Arrays.sort(str2Arr);

        return Arrays.equals(str1Arr,str2Arr);
    }
}
