package com.dsa.questions.arrays;

/**
 * Question 16: Find the Largest Sum of a Contiguous Subarray (Kadane's Algorithm)
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Arrays, Dynamic Programming
 * 
 * PROBLEM DESCRIPTION:
 * Find the maximum sum of any contiguous subarray.
 * 
 * Example:
 * Input: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
 * Output: 6 (subarray [4, -1, 2, 1])
 * 
 * HINTS:
 * 1. Use Kadane's Algorithm
 * 2. Track current sum and maximum sum
 * 3. For each element, decide: add to current sum or start fresh
 * 4. Update max sum if current sum is greater
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q16_KadaneAlgorithm {
    
    public static int maxSubarraySum(int[] arr) {
        // TODO: Implement this method
        // Step 1: Initialize maxSum = arr[0], currentSum = arr[0]
        // Step 2: Loop from index 1 to end
        // Step 3: currentSum = Math.max(arr[i], currentSum + arr[i])
        // Step 4: maxSum = Math.max(maxSum, currentSum)
        // Step 5: Return maxSum
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 16: Kadane's Algorithm ===\n");
        
        int[] test1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Test 1: [-2, 1, -3, 4, -1, 2, 1, -5, 4]");
        System.out.println("Result: " + maxSubarraySum(test1));
        System.out.println("Expected: 6");
        System.out.println();
        
        int[] test2 = {1, 2, 3, 4, 5};
        System.out.println("Test 2: [1, 2, 3, 4, 5]");
        System.out.println("Result: " + maxSubarraySum(test2));
        System.out.println("Expected: 15");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
