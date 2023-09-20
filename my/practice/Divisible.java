package javapractice.my.practice;

public class Divisible {
    public static void main(String[] args){
        int i = 129;
        if(recur(i,i)==0){
            System.out.println("Number is divisible");
        }
    }

    private static int recur(int i,int actual){
        int rem = i%10;
        int quo = i/10;
        if(rem > 0 && actual%rem == 0){
            recur(quo,actual);
        }
        return rem;
    }
}
