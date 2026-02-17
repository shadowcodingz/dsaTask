package com.dsa.questions.arrays;

/**
 * Question 1: Find the Maximum Element in an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays
 * 
 * PROBLEM DESCRIPTION:
 * Given an array of integers, find and return the maximum (largest) element.
 * 
 * Example:
 * Input: [3, 7, 2, 9, 1, 5]
 * Output: 9
 * 
 * HINTS:
 * 1. Initialize a variable to track the maximum value
 * 2. Start with the first element as the initial maximum
 * 3. Loop through the array and compare each element with current max
 * 4. Update max whenever you find a larger element
 * 5. Don't forget to handle edge cases (null or empty array)
 * 
 * KEY IDEAS:
 * - Linear scan: Check every element once
 * - Tracking variable: Keep updating the maximum as you go
 * - Single pass: O(n) time complexity
 * 
 * TIME COMPLEXITY: O(n) - where n is the length of the array
 * SPACE COMPLEXITY: O(1) - only using one variable to track max
 */
public class Q01_FindMaximumElement {
    
    public static int findMaximum(int[] arr) {
        // TODO: Implement this method
        // Step 1: Check if array is null or empty, throw IllegalArgumentException if so
        // Step 2: Initialize max with first element
        // Step 3: Loop through array starting from index 1
        // Step 4: Update max if current element is greater
        // Step 5: Return max
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 1: Find Maximum Element ===\n");
        
        // Test case 1: Normal array
        int[] test1 = {3, 7, 2, 9, 1, 5};
        System.out.println("Test 1: [3, 7, 2, 9, 1, 5]");
        System.out.println("Expected: 9");
        System.out.println("Result: " + findMaximum(test1));
        System.out.println();
        
        // Test case 2: Negative numbers
        int[] test2 = {-10, -3, -7, -1, -20};
        System.out.println("Test 2: [-10, -3, -7, -1, -20]");
        System.out.println("Expected: -1");
        System.out.println("Result: " + findMaximum(test2));
        System.out.println();
        
        // Test case 3: Single element
        int[] test3 = {42};
        System.out.println("Test 3: [42]");
        System.out.println("Expected: 42");
        System.out.println("Result: " + findMaximum(test3));
        System.out.println();
        
        // Test case 4: Duplicate max values
        int[] test4 = {5, 9, 3, 9, 1};
        System.out.println("Test 4: [5, 9, 3, 9, 1]");
        System.out.println("Expected: 9");
        System.out.println("Result: " + findMaximum(test4));
        System.out.println();
        
        // Test case 5: All same elements
        int[] test5 = {7, 7, 7, 7};
        System.out.println("Test 5: [7, 7, 7, 7]");
        System.out.println("Expected: 7");
        System.out.println("Result: " + findMaximum(test5));
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
