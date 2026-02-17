package com.dsa.questions.numbers;

/**
 * Question 10: Calculate Factorial
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q10_Factorial {
    
    public static long factorial(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Factorial not defined for negative numbers");
        }
        
        if (n == 0 || n == 1) {
            return 1;
        }
        
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 10: Factorial ===\n");
        
        for (int i = 0; i <= 10; i++) {
            System.out.println(i + "! = " + factorial(i));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
