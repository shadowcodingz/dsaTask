package com.dsa.questions.arrays;

/**
 * Question 6: Find the Second Largest Element in an Array
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays
 * TIME COMPLEXITY: O(n) - Single pass through array
 * SPACE COMPLEXITY: O(1) - Only two variables used
 */
public class Q06_SecondLargest {
    
    public static int findSecondLargest(int[] arr) {
        // Edge case: Need at least 2 elements to have a "second" largest
        if (arr == null || arr.length < 2) {
            return -1;  // Return -1 to indicate no second largest exists
        }
        
        // Initialize both to smallest possible integer value
        // This ensures any actual array value will be larger
        // Using Integer.MIN_VALUE instead of 0 handles arrays with all negative numbers
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        
        // Single pass through array - efficient O(n) solution
        for (int num : arr) {
            // Case 1: Found new largest number
            if (num > largest) {
                // IMPORTANT: Update secondLargest BEFORE updating largest
                // The old largest becomes the new second largest
                secondLargest = largest;
                largest = num;  // Update largest to current number
            } 
            // Case 2: Number is not largest, but is greater than secondLargest
            // AND it's not equal to largest (to avoid duplicates)
            else if (num > secondLargest && num != largest) {
                secondLargest = num;  // Update second largest
            }
            // Case 3: Number is smaller than or equal to secondLargest - do nothing
        }
        
        // If secondLargest is still MIN_VALUE, it means all elements were the same
        // Return -1 to indicate no valid second largest exists
        return secondLargest == Integer.MIN_VALUE ? -1 : secondLargest;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 6: Find Second Largest Element ===\n");
        
        // Test case 1: Normal array with distinct values
        int[] test1 = {12, 35, 1, 10, 34, 1};
        System.out.println("Test 1: [12, 35, 1, 10, 34, 1]");
        System.out.println("Result: " + findSecondLargest(test1));
        System.out.println("Expected: 34\n");
        
        // Test case 2: Array with duplicate largest values
        // Second largest should be 5, not the duplicate 10
        int[] test2 = {10, 5, 10};
        System.out.println("Test 2: [10, 5, 10]");
        System.out.println("Result: " + findSecondLargest(test2));
        System.out.println("Expected: 5\n");
        
        // Test case 3: All elements are the same
        // No second largest exists, should return -1
        int[] test3 = {5, 5, 5};
        System.out.println("Test 3: [5, 5, 5]");
        System.out.println("Result: " + findSecondLargest(test3));
        System.out.println("Expected: -1\n");
        
        System.out.println("All tests completed!");
    }
}
