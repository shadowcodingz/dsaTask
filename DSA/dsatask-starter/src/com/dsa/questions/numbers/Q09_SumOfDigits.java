package com.dsa.questions.numbers;

/**
 * Question 9: Find the Sum of Digits of a Number
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Given an integer, find the sum of its digits.
 * 
 * Example:
 * Input: 1234
 * Output: 10 (1+2+3+4)
 * 
 * HINTS:
 * 1. Use modulo (%) to get last digit
 * 2. Use division (/) to remove last digit
 * 3. Repeat until number becomes 0
 * 
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q09_SumOfDigits {
    
    public static int sumOfDigits(int n) {
        // TODO: Implement this method
        // Step 1: Handle negative numbers with Math.abs()
        // Step 2: Initialize sum = 0
        // Step 3: While n > 0
        // Step 4: Add n % 10 to sum (last digit)
        // Step 5: n = n / 10 (remove last digit)
        // Step 6: Return sum
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 9: Sum of Digits ===\n");
        
        int[] tests = {1234, 9876, 100, 0, -456};
        for (int num : tests) {
            System.out.println("Sum of digits of " + num + " = " + sumOfDigits(num));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
