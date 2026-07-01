package javapractice.my.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArraysAsList {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        List list = Arrays.asList(arr);
        list.add(6);
        for(int i=0; i<list.size();i++){
            System.out.println(i+",");
        }

    }
}
