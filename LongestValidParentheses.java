import java.util.*;

public class LongestValidParentheses {

    public static int longestValidParentheses(String s) {
        int maxLength = 0;
        Stack<Integer> stack = new Stack<>();
        
        
        stack.push(-1);

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            if (currentChar == '(') {
                
                stack.push(i);
            } else {
                
                stack.pop();

                if (stack.isEmpty()) {
                    
                    stack.push(i);
                } else {
                   
                    maxLength = Math.max(maxLength, i - stack.peek());
                }
            }
        }

        return maxLength;
    }

    public static void main(String[] args) {
        System.out.println("Example 1 " + longestValidParentheses("(()"));      // Output: 2
        System.out.println("Example 2 " + longestValidParentheses(")()())"));   // Output: 4
        System.out.println("Example 3 " + longestValidParentheses(""));         // Output: 0
    }
}
    

