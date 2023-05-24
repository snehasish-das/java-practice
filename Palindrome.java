package javapractice;

public class Palindrome {
    public static void main(String[] args) {
        String str = "zexrctyhu";
        int length = str.length();
        boolean isPalindrome=true;
        for(int i=0,j=length-1;i<length && j>=0;i++,j--){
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
