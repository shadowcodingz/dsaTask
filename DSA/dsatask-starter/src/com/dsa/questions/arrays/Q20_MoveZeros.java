package com.dsa.questions.arrays;

/**
 * Question 20: Move All Zeros to the End of an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays
 * 
 * PROBLEM DESCRIPTION:
 * Move all zeros in an array to the end while maintaining the order of non-zero elements.
 * 
 * Example:
 * Input: [0, 1, 0, 3, 12]
 * Output: [1, 3, 12, 0, 0]
 * 
 * HINTS:
 * 1. Use two-pointer technique
 * 2. One pointer tracks position for next non-zero element
 * 3. Loop through array, when you find non-zero, place it at the tracked position
 * 4. Fill remaining positions with zeros
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q20_MoveZeros {
    
    public static void moveZerosToEnd(int[] arr) {
        // TODO: Implement this method
        // Step 1: Initialize pointer nonZeroPos = 0
        // Step 2: Loop through array
        // Step 3: If element is non-zero, place it at arr[nonZeroPos] and increment nonZeroPos
        // Step 4: After loop, fill remaining positions with zeros
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 20: Move Zeros to End ===\n");
        
        int[] test1 = {0, 1, 0, 3, 12};
        System.out.println("Test 1: Before: [0, 1, 0, 3, 12]");
        moveZerosToEnd(test1);
        System.out.print("After: [");
        for (int i = 0; i < test1.length; i++) {
            System.out.print(test1[i] + (i < test1.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [1, 3, 12, 0, 0]");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
