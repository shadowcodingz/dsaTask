package com.dsa.questions.arrays;

/**
 * Question 20: Move Zeros to End
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays
 * TIME COMPLEXITY: O(n) - Single pass
 * SPACE COMPLEXITY: O(1) - In-place modification
 */
public class Q20_MoveZeros {
    
    public static void moveZerosToEnd(int[] arr) {
        // Two-pointer technique:
        // nonZeroPos: tracks where the next non-zero element should be placed
        // i (in loop): scans through array looking for non-zero elements
        int nonZeroPos = 0;
        
        // First pass: Move all non-zero elements to the front
        // This maintains the relative order of non-zero elements
        for (int i = 0; i < arr.length; i++) {
            // Found a non-zero element
            if (arr[i] != 0) {
                // Place it at nonZeroPos position
                // This effectively shifts all non-zeros to the left
                arr[nonZeroPos++] = arr[i];
                // nonZeroPos++ increments AFTER using the value (post-increment)
                // So we use current nonZeroPos, then increment for next time
            }
            // If element is zero, we skip it (don't increment nonZeroPos)
        }
        
        // Second pass: Fill remaining positions with zeros
        // After moving all non-zeros, everything from nonZeroPos to end should be zero
        while (nonZeroPos < arr.length) {
            arr[nonZeroPos++] = 0;  // Set to zero and move to next position
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 20: Move Zeros to End ===\n");
        
        // Test case: Array with zeros scattered throughout
        // Non-zeros [1, 3, 12] should maintain their order
        // Zeros should all move to the end
        int[] test1 = {0, 1, 0, 3, 12};
        System.out.println("Before: [0, 1, 0, 3, 12]");
        moveZerosToEnd(test1);  // Modifies array in-place
        System.out.print("After:  [");
        for (int i = 0; i < test1.length; i++) {
            System.out.print(test1[i] + (i < test1.length - 1 ? ", " : ""));
        }
        System.out.println("]\nExpected: [1, 3, 12, 0, 0]\n");
        
        System.out.println("All tests completed!");
    }
}
