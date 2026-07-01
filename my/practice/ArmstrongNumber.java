package javapractice.my.practice;

import java.util.ArrayList;

public class ArmstrongNumber {
    public static void main(String[] args) {
        isArmstrongNumber(153);
        System.out.println("\n=======\n");
        isArmstrongNumber(1600);
    }

    private static void isArmstrongNumber(int i) {
        int initialNum = i;
        ArrayList<Integer> numList = new ArrayList();
        while(i/10 > 0){
            numList.add(i%10);
            i=i/10;
        }
        numList.add(i);
        //System.out.println("Set : "+numList);
        int sum = 0;
        for(int num : numList){
            sum+= Math.pow(num, numList.size());
        }
        //System.out.println("Sum : "+sum);
        if(sum == initialNum)
            System.out.println(initialNum+" is an Armstrong Number");
        else
            System.out.println(initialNum+" is not an Armstrong Number");
    }
}
