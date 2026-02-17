package com.dsa.questions.numbers;

/**
 * Question 24: Find the GCD of Two Numbers
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Find the Greatest Common Divisor (GCD) of two numbers.
 * 
 * Example:
 * Input: 48, 18
 * Output: 6
 * 
 * HINTS:
 * 1. Use Euclidean algorithm
 * 2. GCD(a, b) = GCD(b, a % b)
 * 3. Base case: GCD(a, 0) = a
 * 
 * TIME COMPLEXITY: O(log min(a,b))
 * SPACE COMPLEXITY: O(1)
 */
public class Q24_GCD {
    
    public static int gcd(int a, int b) {
        // TODO: Implement this method
        // Step 1: Handle negative numbers with Math.abs()
        // Step 2: While b != 0
        // Step 3: temp = b, b = a % b, a = temp
        // Step 4: Return a
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 24: GCD ===\n");
        
        int[][] tests = {{48, 18}, {100, 50}, {17, 19}, {54, 24}};
        for (int[] pair : tests) {
            System.out.println("GCD(" + pair[0] + ", " + pair[1] + ") = " + gcd(pair[0], pair[1]));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
