package javapractice;

import java.util.HashMap;
import java.util.Map;

public class MissingNumberInArr {
    public static void main (String []args){
        Map<Integer,Integer> map = new HashMap<>();
        int arr[] = {1, 2, 4, 6, 3, 7, 8};
        int missingNum = 1;
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]==missingNum){
                missingNum++;
            }
            else{
                missingNum=arr[i];
            }
        }
    }
}
