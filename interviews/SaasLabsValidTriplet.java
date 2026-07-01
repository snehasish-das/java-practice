package javapractice.interviews;

import java.security.Key;

public class SaasLabsValidTriplet {
    public static void main(String[] args) {
        int[] arr={4,3,7,6,8};

        //{4,3} =Key, 7,6,8
        if(arr.length<3){
            System.out.println("No valid triplets");
        }

        for(int i=0;i<arr.length-2; i++){
            if((arr[i]+arr[i+1])>arr[i+2]){
                //System.out.println("DBG: >");
                System.out.println("Valid Triplet: {"+arr[i]+","+arr[i+1]+","+arr[i+2]+"}");
            }else{
                //System.out.println("DBG : Else");
                System.out.println("Invalid Triplet: {"+arr[i]+","+arr[i+1]+","+arr[i+2]+"}");

            }
        }
    }
}
