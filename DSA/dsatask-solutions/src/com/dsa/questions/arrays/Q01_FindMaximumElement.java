package com.dsa.questions.arrays;

/**
 * Question 1: Find the Maximum Element in an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays
 * TIME COMPLEXITY: O(n) - We visit each element once
 * SPACE COMPLEXITY: O(1) - Only using one variable
 */
public class Q01_FindMaximumElement {
    
    public static int findMaximum(int[] arr) {
        // Check if array is null or empty - prevents NullPointerException and handles edge case
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }
        
        // Initialize max with first element - this is our starting point for comparison
        // We assume the first element is the maximum initially
        int max = arr[0];
        
        // Loop through array starting from index 1 (we already have arr[0] as max)
        // This saves one unnecessary comparison
        for (int i = 1; i < arr.length; i++) {
            // Compare current element with max
            // If current element is greater, update max
            if (arr[i] > max) {
                max = arr[i];  // Update max to the larger value
            }
        }
        
        // Return the maximum value found
        return max;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 1: Find Maximum Element ===\n");
        
        // Test case 1: Normal array with positive numbers
        int[] test1 = {3, 7, 2, 9, 1, 5};
        System.out.println("Test 1: [3, 7, 2, 9, 1, 5]");
        System.out.println("Result: " + findMaximum(test1));
        System.out.println("Expected: 9\n");
        
        // Test case 2: Array with all negative numbers
        // Tests if algorithm works with negatives (max should be -1, the least negative)
        int[] test2 = {-10, -3, -7, -1, -20};
        System.out.println("Test 2: [-10, -3, -7, -1, -20]");
        System.out.println("Result: " + findMaximum(test2));
        System.out.println("Expected: -1\n");
        
        // Test case 3: Single element array
        // Tests edge case where array has only one element
        int[] test3 = {42};
        System.out.println("Test 3: [42]");
        System.out.println("Result: " + findMaximum(test3));
        System.out.println("Expected: 42\n");
        
        System.out.println("All tests completed!");
    }
}
