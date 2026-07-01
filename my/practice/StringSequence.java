package javapractice.my.practice;

/**
 * Given a string, you are only allowed to print the same char n times contiguously
 */
public class StringSequence {
    public static void main(String[] args) {
        String str = "aaaabcdaaabbbcccdddee";
        int max = 3, count=1;

        System.out.print(str.charAt(0));
        for(int i=1; i<str.length(); i++){
            if(str.charAt(i) != str.charAt(i-1)){
                count = 1;
                System.out.print(str.charAt(i));
            }else{
                if(count<max){
                   System.out.print(str.charAt(i));
                   count++;
                }
            }
        }
    }
}
