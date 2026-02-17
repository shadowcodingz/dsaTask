package com.dsa.questions.datastructures;

import java.util.Stack;

/**
 * Question 29: Check Balanced Brackets
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Data Structures, Stacks
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q29_BalancedBrackets {
    
    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();
        
        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) {
                    return false;
                }
                
                char top = stack.pop();
                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '[')) {
                    return false;
                }
            }
        }
        
        return stack.isEmpty();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 29: Balanced Brackets ===\n");
        
        String[] tests = {
            "{[()]}",
            "{[(])}",
            "((()))",
            "((())",
            "({[]})"
        };
        
        for (String test : tests) {
            System.out.println("\"" + test + "\" is " + 
                (isBalanced(test) ? "BALANCED" : "NOT BALANCED"));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
