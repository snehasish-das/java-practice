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
        boolean flag=true;
        Stack<Character> stack = new Stack();
        for(int i=0; i<input.length(); i++){
            if(input.charAt(i) == '[' || input.charAt(i) == '{' || input.charAt(i) == '(' ){
                System.out.println("Pushing "+input.charAt(i));
                stack.push(input.charAt(i));
            }
            else{
                try {
                    char ch = stack.pop();
                    System.out.println("Popped " + ch);
                    if (input.charAt(i) == ')') {
                        System.out.println("checking )");
                        if (ch == '}' || ch == ']') {
                            flag = false;
                            break;
                        }
                    } else if (input.charAt(i) == '}') {
                        System.out.println("checking }");
                        if (ch == ')' || ch == ']') {
                            flag = false;
                            break;
                        }
                    } else {
                        System.out.println("checking ]");
                        if (ch == ')' || ch == '}') {
                            flag = false;
                            break;
                        }
                    }
                }
                catch (Exception e){
                    return false;
                }
            }
        }
        if(!stack.isEmpty()){
            System.out.println("final stack is not empty");
            flag = false;
        }
        return flag;
    }
}
