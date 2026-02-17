package com.dsa.questions.numbers;

/**
 * Question 4: Check if a Number is Prime
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * A prime number is greater than 1 and has no divisors other than 1 and itself.
 * 
 * Example:
 * Input: 7
 * Output: true
 * 
 * HINTS:
 * 1. Numbers ≤ 1 are not prime
 * 2. 2 is the only even prime
 * 3. Only check divisors up to √n
 * 4. After checking 2, only check odd numbers
 * 
 * TIME COMPLEXITY: O(√n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q04_CheckPrime {
    
    public static boolean isPrime(int n) {
        // TODO: Implement this method
        // Step 1: If n <= 1, return false
        // Step 2: If n == 2, return true
        // Step 3: If n % 2 == 0, return false (even numbers except 2)
        // Step 4: Loop from i = 3 to √n, increment by 2 (odd numbers only)
        // Step 5: If n % i == 0, return false
        // Step 6: Return true
        
        throw new UnsupportedOperationException("Not implemented yet");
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
