package javapractice.my.practice;

public class StringVsString {
    public static void main(String[] args) {
        String pass = "Welcome1";
        String pass1 = new String("Welcome1");

        if(pass.equals(pass1)){
            System.out.println("You were wrong");
        }
        else{
            System.out.println("Bhad me jao");
        }
    }
}
