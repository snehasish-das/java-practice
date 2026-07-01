package javapractice.my.practice;

public class RecursiveOutput {
    public static void main(String[] args) {
        System.out.println(foo(8));
    }

    public static int foo(int x){
        if(x<=0){
            return 0;
        }else{
            x=foo(x-2)+x;
        }
        return x;
    }
}
