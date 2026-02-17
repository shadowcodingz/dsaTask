package com.dsa.questions.arrays;

/**
 * Question 11: Merge Two Sorted Arrays
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays
 * 
 * PROBLEM DESCRIPTION:
 * Given two sorted arrays, merge them into a single sorted array.
 * 
 * Example:
 * Input: arr1 = [1, 3, 5, 7], arr2 = [2, 4, 6, 8]
 * Output: [1, 2, 3, 4, 5, 6, 7, 8]
 * 
 * HINTS:
 * 1. Use two-pointer technique
 * 2. Compare elements from both arrays and pick smaller one
 * 3. Move the pointer of the array from which element was picked
 * 4. Handle remaining elements when one array is exhausted
 * 
 * TIME COMPLEXITY: O(n + m)
 * SPACE COMPLEXITY: O(n + m)
 */
public class Q11_MergeSortedArrays {
    
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        // TODO: Implement this method
        // Step 1: Create result array of size arr1.length + arr2.length
        // Step 2: Use three pointers: i for arr1, j for arr2, k for result
        // Step 3: While both i and j are within bounds, compare and add smaller element
        // Step 4: Copy remaining elements from arr1 (if any)
        // Step 5: Copy remaining elements from arr2 (if any)
        // Step 6: Return result array
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 11: Merge Two Sorted Arrays ===\n");
        
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};
        int[] result = mergeSortedArrays(arr1, arr2);
        System.out.println("Test 1:");
        System.out.print("Result: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + (i < result.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [1, 2, 3, 4, 5, 6, 7, 8]");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
