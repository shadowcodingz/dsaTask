package com.dsa.questions.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * Question 15: Remove Duplicate Elements from an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays, HashSet
 * 
 * PROBLEM DESCRIPTION:
 * Remove duplicate elements from an array and return array with unique elements.
 * 
 * Example:
 * Input: [1, 2, 2, 3, 4, 4, 5]
 * Output: [1, 2, 3, 4, 5]
 * 
 * HINTS:
 * 1. Use HashSet to track unique elements
 * 2. Loop through array and add to set
 * 3. Convert set back to array
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q15_RemoveDuplicates {
    
    public static int[] removeDuplicates(int[] arr) {
        // TODO: Implement this method
        // Step 1: Create a HashSet<Integer>
        // Step 2: Loop through array and add each element to set
        // Step 3: Create result array of size set.size()
        // Step 4: Copy elements from set to result array
        // Step 5: Return result array
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 15: Remove Duplicates ===\n");
        
        int[] test1 = {1, 2, 2, 3, 4, 4, 5};
        int[] result = removeDuplicates(test1);
        System.out.println("Test 1: [1, 2, 2, 3, 4, 4, 5]");
        System.out.print("Result: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + (i < result.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [1, 2, 3, 4, 5] (order may vary)");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
