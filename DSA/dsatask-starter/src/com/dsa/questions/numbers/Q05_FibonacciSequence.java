package com.dsa.questions.numbers;

/**
 * Question 5: Print Fibonacci Sequence up to N Terms
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Print first N terms of Fibonacci sequence: 0, 1, 1, 2, 3, 5, 8, 13...
 * 
 * HINTS:
 * 1. Start with 0 and 1
 * 2. Each next number = sum of previous two
 * 3. Use two variables to track last two numbers
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q05_FibonacciSequence {
    
    public static void printFibonacci(int n) {
        // TODO: Implement this method
        // Step 1: If n >= 1, print 0
        // Step 2: If n >= 2, print 1
        // Step 3: Initialize prev1 = 0, prev2 = 1
        // Step 4: Loop from i = 3 to n
        // Step 5: Calculate current = prev1 + prev2, print it
        // Step 6: Update prev1 = prev2, prev2 = current
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 5: Fibonacci Sequence ===\n");
        
        System.out.print("First 10 terms: ");
        printFibonacci(10);
        System.out.println("\nExpected: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34");
        
        System.out.println("\nAll tests completed!");
    }
}
