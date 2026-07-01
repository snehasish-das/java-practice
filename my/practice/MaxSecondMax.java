package javapractice.my.practice;

public class MaxSecondMax {
    public static void main (String []args){
        int arr[] =  {5,34,78,2,45,1,99,23};
        int max = arr[0];
        int secMax = arr[1];
        if(arr[0]<arr[1]){
            max = arr[1];
            secMax = arr[0];
        }
        for (int i=0; i<arr.length; i++){
            if(arr[i]>secMax){
                if(arr[i]>max) {
                    secMax = max;
                    max = arr[i];
                }
                else{
                    secMax = arr[i];
                }
            }
        }

        System.out.println("Highest value : "+max+", " +
                "\nSecond highest value : "+secMax);
    }
}
