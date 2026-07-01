package javapractice.leetcode.Topic2_Strings;

public class Palindrome {
    public static void main(String[] args) {
        String str ="A man, a plan, a canal: Panama";
        System.out.println("String '"+str+"' is "+(isPalindrome(str)?"":"not ")+"a palindrome");
    }
    public static boolean isPalindrome(String s) {
        String str = "";
        for(char c : s.toCharArray()){
            if(Character.isLetterOrDigit(c)){
                str += c;
            }
        }
        str = str.toLowerCase();
        for(int i=0; i<str.length()/2; i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }
}
