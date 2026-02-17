package com.dsa.questions.numbers;

/**
 * Question 10: Calculate the Factorial of a Number
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Calculate n! = n × (n-1) × (n-2) × ... × 1
 * 
 * Example:
 * Input: 5
 * Output: 120 (5×4×3×2×1)
 * 
 * HINTS:
 * 1. 0! = 1 by definition
 * 2. Use loop to multiply from 1 to n
 * 3. Use long to avoid overflow
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q10_Factorial {
    
    public static long factorial(int n) {
        // TODO: Implement this method
        // Step 1: If n < 0, throw IllegalArgumentException
        // Step 2: If n == 0 or n == 1, return 1
        // Step 3: Initialize result = 1
        // Step 4: Loop from i = 2 to n
        // Step 5: result *= i
        // Step 6: Return result
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 10: Factorial ===\n");
        
        for (int i = 0; i <= 10; i++) {
            System.out.println(i + "! = " + factorial(i));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
