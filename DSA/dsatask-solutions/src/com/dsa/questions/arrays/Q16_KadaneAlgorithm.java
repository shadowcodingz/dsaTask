package com.dsa.questions.arrays;

/**
 * Question 16: Kadane's Algorithm (Maximum Subarray Sum)
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Arrays, Dynamic Programming
 * TIME COMPLEXITY: O(n) - Single pass
 * SPACE COMPLEXITY: O(1) - Only two variables
 */
public class Q16_KadaneAlgorithm {
    
    public static int maxSubarraySum(int[] arr) {
        // Initialize both to first element
        // maxSum: tracks the maximum sum found so far (global maximum)
        // currentSum: tracks the sum of current subarray being considered (local maximum)
        int maxSum = arr[0];
        int currentSum = arr[0];
        
        // Start from index 1 since we already used arr[0]
        for (int i = 1; i < arr.length; i++) {
            // KEY DECISION: Should we extend the current subarray or start fresh?
            // If adding current element to currentSum gives us more than starting fresh,
            // we extend the subarray. Otherwise, we start a new subarray from current element.
            // 
            // Example: currentSum = -5, arr[i] = 3
            // currentSum + arr[i] = -5 + 3 = -2 (extending)
            // arr[i] = 3 (starting fresh)
            // We choose 3 because it's better than -2
            currentSum = Math.max(arr[i], currentSum + arr[i]);
            
            // Update global maximum if current subarray sum is better
            // This keeps track of the best sum we've seen across all subarrays
            maxSum = Math.max(maxSum, currentSum);
        }
        
        // Return the maximum sum found
        return maxSum;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 16: Kadane's Algorithm ===\n");
        
        // Test case 1: Mix of positive and negative numbers
        // The subarray [4, -1, 2, 1] gives maximum sum of 6
        int[] test1 = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println("Test 1: [-2, 1, -3, 4, -1, 2, 1, -5, 4]");
        System.out.println("Result: " + maxSubarraySum(test1));
        System.out.println("Expected: 6 (subarray [4, -1, 2, 1])\n");
        
        // Test case 2: All positive numbers
        // Best subarray is the entire array
        int[] test2 = {1, 2, 3, 4, 5};
        System.out.println("Test 2: [1, 2, 3, 4, 5]");
        System.out.println("Result: " + maxSubarraySum(test2));
        System.out.println("Expected: 15\n");
        
        System.out.println("All tests completed!");
    }
}
