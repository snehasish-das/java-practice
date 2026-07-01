package javapractice.leetcode.Topic2_Strings;

/**
 * 7. Reverse Integer
 * Medium
 *
 * Given a signed 32-bit integer x, return x with its digits reversed. If reversing x causes the value to go outside the signed 32-bit integer range [-231, 231 - 1], then return 0.
 * Assume the environment does not allow you to store 64-bit integers (signed or unsigned).
 *
 * Example 1:
 *
 * Input: x = 123
 * Output: 321
 */
public class ReverseInteger {
    public static void main(String[] args) {
        System.out.println("Output: "+ reverse(1534236469));
    }

    public static int reverse(int x) {
        long result = 0;

        while(x/10 != x){
            int mod = x%10;
            result = (result*10)+mod;
            x = x/10;
        }

        if(result > Integer.MAX_VALUE || result < Integer.MIN_VALUE){
            return 0;
        }
        return (int) result;
    }
}
