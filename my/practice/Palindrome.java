package javapractice.my.practice;

public class Palindrome {
    public static void main(String[] args) {
        String str = "MALAYALAM";
        int length = str.length()/2;
        boolean isPalindrome=true;
        for(int i=0,j=str.length()-1;i<length && j>=length;i++,j--){
            if(str.charAt(i)!=str.charAt(j)){
                isPalindrome=false;
                System.out.println(str+" is not a palindrome");
                break;
            }
        }
        if(isPalindrome){
            System.out.println(str+" is palindrome");
        }
    }
}
