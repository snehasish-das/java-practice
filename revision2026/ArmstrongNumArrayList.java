package javapractice.revision2026;

import java.util.ArrayList;

public class ArmstrongNumArrayList {
    public static void main(String[] args) {
        int num = 153, nonum = 1600;
        String out = isArmstrongNum(num)?"":"not ";
        System.out.println("Number "+num+" is "+out+"an armstrong number");
    }

    private static boolean isArmstrongNum(int num) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        while(num/10 > 0){
            arrayList.add(num%10);
            num = num/10;
        }
        arrayList.add(num);
        System.out.println("Arraylist: "+arrayList.toString());
        int powNum = 0;
        for(int i=0; i<arrayList.size(); i++){
            powNum += Math.pow(arrayList.get(i), arrayList.size());
        }
        System.out.println("PowNum: "+powNum);
        return powNum==num;
    }
}
