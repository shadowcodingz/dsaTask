package com.dsa.questions.arrays;

/**
 * Question 6: Find the Second Largest Element in an Array
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays
 * 
 * PROBLEM DESCRIPTION:
 * Given an array of integers, find the second largest element.
 * If there is no second largest (e.g., all elements are same), return -1.
 * 
 * Example:
 * Input: [12, 35, 1, 10, 34, 1]
 * Output: 34
 * 
 * HINTS:
 * 1. Track two variables: largest and secondLargest
 * 2. Initialize both to Integer.MIN_VALUE
 * 3. In one pass, update both variables appropriately
 * 4. Handle edge cases: less than 2 elements, all elements same
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q06_SecondLargest {
    
    public static int findSecondLargest(int[] arr) {
        // TODO: Implement this method
        // Step 1: Check if array has less than 2 elements
        // Step 2: Initialize largest and secondLargest to Integer.MIN_VALUE
        // Step 3: Loop through array
        // Step 4: If element > largest, update secondLargest = largest, then largest = element
        // Step 5: Else if element > secondLargest and element != largest, update secondLargest
        // Step 6: Return secondLargest (or -1 if not found)
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 6: Find Second Largest Element ===\n");
        
        int[] test1 = {12, 35, 1, 10, 34, 1};
        System.out.println("Test 1: [12, 35, 1, 10, 34, 1]");
        System.out.println("Expected: 34");
        System.out.println("Result: " + findSecondLargest(test1));
        System.out.println();
        
        int[] test2 = {10, 5, 10};
        System.out.println("Test 2: [10, 5, 10]");
        System.out.println("Expected: 5");
        System.out.println("Result: " + findSecondLargest(test2));
        System.out.println();
        
        int[] test3 = {5, 5, 5};
        System.out.println("Test 3: [5, 5, 5]");
        System.out.println("Expected: -1");
        System.out.println("Result: " + findSecondLargest(test3));
        System.out.println();
        
        int[] test4 = {1, 2};
        System.out.println("Test 4: [1, 2]");
        System.out.println("Expected: 1");
        System.out.println("Result: " + findSecondLargest(test4));
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
