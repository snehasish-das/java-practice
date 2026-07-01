package javapractice.my.practice;

/**
 * Check if all digits of a number divide it
 */
public class Divisible {
    public static void main(String[] args){
        int i = 128;
        System.out.println(divisible(i)?i+" is divisible":i+" is not divisible");
    }

    private static boolean divisible(int i){
        int rem = i%10;
        while(i>0){
            //System.out.println("Number : "+i+", rem : "+rem);
            if(rem != 0 && (i%rem) != 0) {
                return false;
            }
            i/=10;
            rem = i%10;
        }
        return true;
    }
}
