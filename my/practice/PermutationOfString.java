package javapractice.my.practice;

public class PermutationOfString {
    public static void main(String[] args) {
        String str = "dog";
        printPermutation(str, "");
    }

    // Function to print all the permutations of str
    private static void printPermutation(String str, String ans)
    {
        // If string is empty, break condition
        if (str.length() == 0) {
            System.out.print(ans + " ");
            return;
        }

        for (int i = 0; i < str.length(); i++) {
            // Rest of the string after excluding the ith character
            String ros = str.substring(0, i) + str.substring(i + 1);
            // Recursive call
            printPermutation(ros, ans + str.charAt(i));
        }
    }
}
