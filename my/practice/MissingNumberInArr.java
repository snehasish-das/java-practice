package javapractice.my.practice;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MissingNumberInArr {
    public static void main (String []args){
        int arr[] = {1, 2, 4, 6, 3, 7, 8};
        Arrays.sort(arr);
        int missingNum = arr[0];
        for(int i=0;i<arr.length-1;i++){
            System.out.println("Comparing "+arr[i]+" with "+missingNum);
            if(arr[i]==missingNum){
                missingNum++;
            }
            else{
                System.out.println("Missing number:"+missingNum);
                break;
            }
        }
    }
}
