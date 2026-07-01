package javapractice.revision2026;

public class AnagramString {
    public static void main(String[] args) {
        String str1 = "Hitler Woman", str2 = "Mother in law";
        if(isAnagram(str1, str2)){
            System.out.println("String "+str1+" and "+str2+" are anagrams");
        }else{
            System.out.println("String "+str1+" and "+str2+" are not anagrams");
        }
    }
    private static boolean isAnagram(String str1, String str2){
        str1 = str1.toLowerCase().replaceAll(" ", "");
        str2 = str2.toLowerCase().replaceAll(" ", "");

        if(str1.length() != str2.length()){
            return false;
        }

        for(int i=0; i<str1.length(); i++){
            int index = 0;
            try {
                index = str2.indexOf(str1.charAt(i));
            }catch (Exception e){
                System.out.println("Char "+str1.charAt(i)+" not found in second string "+str2);
            }
            str2 = str2.substring(0,index)+str2.substring(index+1);
        }
        return true;
    }
}
