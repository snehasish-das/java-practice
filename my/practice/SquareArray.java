package javapractice.my.practice;

import java.util.ArrayList;
import java.util.List;

public class SquareArray {
    public static void main(String []args){
        int arr[]= {1, 30, 3, 8, 64};
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            int x = arr[i]*arr[i];
            for (int j=0; j<arr.length; j++){
                if(arr[j]==x){
                    list.add(arr[i]);
                }
            }
        }
        System.out.println("Output : "+list.size());
    }
}
