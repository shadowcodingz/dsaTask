package com.dsa.questions.numbers;

/**
 * Question 22: Check if a Number is a Perfect Square
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Check if a number is a perfect square (square of an integer).
 * 
 * Example:
 * Input: 16
 * Output: true (4² = 16)
 * 
 * HINTS:
 * 1. Use Math.sqrt() and check if result is integer
 * 2. Check if sqrt × sqrt == n
 * 
 * TIME COMPLEXITY: O(1)
 * SPACE COMPLEXITY: O(1)
 */
public class Q22_PerfectSquare {
    
    public static boolean isPerfectSquare(int n) {
        // TODO: Implement this method
        // Step 1: If n < 0, return false
        // Step 2: Calculate sqrt = (int) Math.sqrt(n)
        // Step 3: Return sqrt * sqrt == n
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 22: Perfect Square ===\n");
        
        int[] tests = {0, 1, 4, 9, 16, 25, 20, 100, 121, 150};
        for (int num : tests) {
            System.out.println(num + " is " + (isPerfectSquare(num) ? "Perfect Square" : "NOT Perfect Square"));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
