package com.dsa.questions.arrays;

/**
 * Question 18: Rotate an Array Left by K Steps
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Arrays
 * 
 * PROBLEM DESCRIPTION:
 * Rotate an array to the left by K positions.
 * 
 * Example:
 * Input: [1, 2, 3, 4, 5], K = 2
 * Output: [3, 4, 5, 1, 2]
 * 
 * HINTS:
 * 1. Use reversal algorithm (optimal O(1) space)
 * 2. Reverse first K elements
 * 3. Reverse remaining elements
 * 4. Reverse entire array
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q18_RotateArray {
    
    public static void rotateLeft(int[] arr, int k) {
        // TODO: Implement this method
        // Step 1: Handle k > arr.length by using k = k % arr.length
        // Step 2: Reverse first k elements
        // Step 3: Reverse remaining n-k elements
        // Step 4: Reverse entire array
        // Helper: Create a reverse(arr, start, end) method
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    private static void reverse(int[] arr, int start, int end) {
        // TODO: Implement helper method to reverse array from start to end
        // Use two pointers and swap elements
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 18: Rotate Array ===\n");
        
        int[] test1 = {1, 2, 3, 4, 5};
        System.out.println("Test 1: Before: [1, 2, 3, 4, 5], K=2");
        rotateLeft(test1, 2);
        System.out.print("After: [");
        for (int i = 0; i < test1.length; i++) {
            System.out.print(test1[i] + (i < test1.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [3, 4, 5, 1, 2]");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
