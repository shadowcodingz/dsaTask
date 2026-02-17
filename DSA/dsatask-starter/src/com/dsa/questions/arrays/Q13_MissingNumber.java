package com.dsa.questions.arrays;

/**
 * Question 13: Find the Missing Number in a Range (1 to N)
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays, Mathematics
 * 
 * PROBLEM DESCRIPTION:
 * Given an array containing n distinct numbers from 1 to n+1, find the missing number.
 * 
 * Example:
 * Input: [1, 2, 4, 5, 6] (n=5, range is 1 to 6)
 * Output: 3
 * 
 * HINTS:
 * 1. Use sum formula: sum of 1 to n = n*(n+1)/2
 * 2. Calculate expected sum and actual sum
 * 3. Missing number = expected sum - actual sum
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q13_MissingNumber {
    
    public static int findMissingNumber(int[] arr) {
        // TODO: Implement this method
        // Step 1: Calculate n = arr.length + 1 (since one number is missing)
        // Step 2: Calculate expected sum = n * (n + 1) / 2
        // Step 3: Calculate actual sum by looping through array
        // Step 4: Return expected sum - actual sum
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 13: Find Missing Number ===\n");
        
        int[] test1 = {1, 2, 4, 5, 6};
        System.out.println("Test 1: [1, 2, 4, 5, 6]");
        System.out.println("Result: " + findMissingNumber(test1));
        System.out.println("Expected: 3");
        System.out.println();
        
        int[] test2 = {1, 2, 3, 4, 6, 7, 8};
        System.out.println("Test 2: [1, 2, 3, 4, 6, 7, 8]");
        System.out.println("Result: " + findMissingNumber(test2));
        System.out.println("Expected: 5");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
