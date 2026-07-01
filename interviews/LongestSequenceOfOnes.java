package javapractice.interviews;

/**
 * Print the longest sequence of 1's in the given string with the start and end index
 * e.g. given string 110111001111011111000 will return Seq:11111, Index:[13,17]
 */
public class LongestSequenceOfOnes {
    public static void main(String[] args) {
        String str = "110111001111011111000";
        int tempMax=0, tempIndex=0;
        int max=0, index=0;
        for(int i=1;i<str.length();i++){
            if(str.charAt(i) == '1'){
                tempMax++;
                if(str.charAt(i)!=str.charAt(i-1)){
                    tempIndex=i;
                }
            }else{
                if(max<tempMax){
                    max = tempMax;
                    index = tempIndex;
                    tempMax=0;
                    tempIndex=0;
                }
            }
        }
        System.out.println("Seq:"+str.substring(index, index+max)+", Index["+index+","+(index+max)+"]");
    }
}
