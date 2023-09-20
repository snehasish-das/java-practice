package javapractice.my.practice;

import java.util.HashMap;
import java.util.Map;

public class GenericClass<T> {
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
 }
}
