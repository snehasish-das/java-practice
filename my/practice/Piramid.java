package javapractice.my.practice;

public class Piramid {
    public static void main(String[] args) {
        int level=4;
        piramid(level);
    }

    private static void piramid(int level) {
        int count =0;
        for(int i=0; i<level;i++){
            for (int k = level-1;k>=i;k--){
                System.out.print(" ");
            }
            for (int j=0; j<=i; j++){
                System.out.print("*");
            }
            for (int j=0; j<count; j++){
                System.out.print("*");
            }
            count++;
            System.out.println();
        }
    }
}
