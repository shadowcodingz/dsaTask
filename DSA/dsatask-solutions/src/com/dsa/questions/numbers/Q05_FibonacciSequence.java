package com.dsa.questions.numbers;

/**
 * Question 5: Print Fibonacci Sequence
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q05_FibonacciSequence {
    
    public static void printFibonacci(int n) {
        if (n >= 1) System.out.print("0");
        if (n >= 2) System.out.print(", 1");
        
        int prev1 = 0, prev2 = 1;
        
        for (int i = 3; i <= n; i++) {
            int current = prev1 + prev2;
            System.out.print(", " + current);
            prev1 = prev2;
            prev2 = current;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 5: Fibonacci Sequence ===\n");
        
        System.out.print("First 10 terms: ");
        printFibonacci(10);
        System.out.println("\nExpected: 0, 1, 1, 2, 3, 5, 8, 13, 21, 34\n");
        
        System.out.println("All tests completed!");
    }
}
