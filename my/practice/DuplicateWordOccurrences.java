package javapractice.my.practice;

import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;

//Write a java program to find the duplicate words and their number of occurrences in a string
public class DuplicateWordOccurrences {
    public static void main(String[] args){
        String str = "Question from java concept of the " +
                "day for java interview programs on " +
                "Strings";
        viaLinkedHashMap(str);
        viaHashSet(str);
    }

    private static void viaHashSet(String str) {
        HashSet<String> hashSet = new HashSet<>();
        for(String s : str.split("\\s+")){
            if(!hashSet.add(s))
                System.out.println("The string "+s+ " is duplicate");
        }
    }

    public static void viaLinkedHashMap(String str){
        LinkedHashMap<String,Integer> linkedHashMap= new LinkedHashMap<>();
        for(String currStr:str.split("\\s+")){
            if(linkedHashMap.containsKey(currStr)){
                linkedHashMap.put(currStr,
                        linkedHashMap.get(currStr)+1);
            }
            else {
                linkedHashMap.put(currStr,1);
            }
        }
        //print
        for(Map.Entry<String,Integer> entry :
                linkedHashMap.entrySet()){
            if(entry.getValue()>1){
                System.out.println("Word count for "+entry.getKey()+" : "+entry.getValue());
            }
        }
    }
}
