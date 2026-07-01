package javapractice.my.practice;

import java.util.Stack;

public class StackOfBraces {
    public static void main(String []argh)
    {
        String input = "[{(())}]";
        if(isBalanced(input)){
            System.out.println(input+" is balanced");
        }
        else{
            System.out.println(input+" is not balanced");
        }
    }

    private static boolean isBalanced(String input) {
        Stack<Character> stack = new Stack();
        for(int i=0; i<input.length(); i++){
            if(input.charAt(i) == '[' || input.charAt(i) == '{' || input.charAt(i) == '(' ){
                //System.out.println("Pushing "+input.charAt(i));
                stack.push(input.charAt(i));
            }
            else{
                try {
                    char ch = stack.pop();
                    //System.out.println("Popped " + ch);
                    if (input.charAt(i) == ')') {
                        //System.out.println("checking )");
                        if (ch == '}' || ch == ']') {
                            return false;
                        }
                    } else if (input.charAt(i) == '}') {
                        //System.out.println("checking }");
                        if (ch == ')' || ch == ']') {
                            return false;
                        }
                    } else {
                        //System.out.println("checking ]");
                        if (ch == ')' || ch == '}') {
                            return false;
                        }
                    }
                }
                catch (Exception e){
                    return false;
                }
            }
        }
        if(!stack.isEmpty()){
            //System.out.println("final stack is not empty");
            return false;
        }
        return true;
    }
}
