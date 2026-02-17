package com.dsa.questions.datastructures;

import java.util.Stack;

/**
 * Question 29: Check if Brackets are Balanced
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Data Structures, Stacks
 * 
 * PROBLEM DESCRIPTION:
 * Check if all brackets (), {}, [] are balanced in an expression.
 * 
 * Example:
 * Input: "{[()]}"
 * Output: true
 * 
 * HINTS:
 * 1. Use stack to track opening brackets
 * 2. For opening bracket: push to stack
 * 3. For closing bracket: check if matches top of stack
 * 4. At end, stack should be empty
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q29_BalancedBrackets {
    
    public static boolean isBalanced(String expression) {
        // TODO: Implement this method
        // Step 1: Create a Stack<Character>
        // Step 2: Loop through each character
        // Step 3: If opening bracket (,{,[, push to stack
        // Step 4: If closing bracket ),},]
        //         - Check if stack is empty (return false)
        //         - Pop from stack and check if it matches
        //         - If doesn't match, return false
        // Step 5: After loop, return stack.isEmpty()
        
        throw new UnsupportedOperationException("Not implemented yet");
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
