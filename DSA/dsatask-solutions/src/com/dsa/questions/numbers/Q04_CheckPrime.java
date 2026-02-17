package com.dsa.questions.numbers;

/**
 * Question 4: Check if Number is Prime
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(√n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q04_CheckPrime {
    
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 4: Check if Prime ===\n");
        
        int[] tests = {1, 2, 3, 4, 5, 7, 11, 12, 17, 20, 29};
        for (int num : tests) {
            System.out.println(num + " is " + (isPrime(num) ? "PRIME" : "NOT PRIME"));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
