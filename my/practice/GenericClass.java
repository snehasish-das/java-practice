package javapractice.my.practice;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class GenericClass<T> {
    public static void main(String[] args) {
        declareMap();
    }
 T writerObject;
 public void someMethod(Object writerObject){
     writerObject = this.writerObject;
 }

 public static void declareMap(){
     Map<String,String> map = new HashMap<>();
     map.put("Key","Value");

     for (Map.Entry<String,String> entry : map.entrySet()){
         System.out.println("key: "+entry.getKey()+", value: "+entry.getValue());
     }

     if(map.containsValue("Value")){
         System.out.println("map.containsValue() works");
     }

     if(map.containsKey("Key")){
         System.out.println("map.containsKey() works");
     }

     if(map.values().contains("Value")){
         System.out.println("map.values().contains() works");
     }

     if(map.keySet().contains("Key")){
         System.out.println("map.keySet().contains() works");
     }
 }
}
