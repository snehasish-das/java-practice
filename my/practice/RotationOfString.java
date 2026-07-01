package javapractice.my.practice;

//Write a java program to check whether one string is a rotation of another
public class RotationOfString {
    public static void main(String[] dar){
        String str1="IamSnehasish";
        String str2 = "SnehasishIam";

        String concatStr1 = str1+str1;
        if(concatStr1.contains(str2)){
            System.out.println(str2+" is rotation of "+str1);
        }
        else {
            System.out.println(str2+" is not rotation of "+str1);
        }
    }
}
