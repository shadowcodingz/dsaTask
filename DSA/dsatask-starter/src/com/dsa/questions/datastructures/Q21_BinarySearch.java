package com.dsa.questions.datastructures;

/**
 * Question 21: Implement Binary Search on a Sorted Array
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Data Structures, Algorithms
 * 
 * PROBLEM DESCRIPTION:
 * Implement binary search to find an element in a sorted array.
 * Return index if found, -1 otherwise.
 * 
 * Example:
 * Input: arr = [1, 3, 5, 7, 9], target = 7
 * Output: 3
 * 
 * HINTS:
 * 1. Array must be sorted
 * 2. Compare target with middle element
 * 3. If target < middle, search left half
 * 4. If target > middle, search right half
 * 
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q21_BinarySearch {
    
    public static int binarySearch(int[] arr, int target) {
        // TODO: Implement this method
        // Step 1: Initialize left = 0, right = arr.length - 1
        // Step 2: While left <= right
        // Step 3: Calculate mid = left + (right - left) / 2
        // Step 4: If arr[mid] == target, return mid
        // Step 5: If arr[mid] < target, left = mid + 1
        // Step 6: Else right = mid - 1
        // Step 7: Return -1 if not found
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 21: Binary Search ===\n");
        
        int[] arr = {1, 3, 5, 7, 9, 11, 13, 15};
        int[] targets = {7, 1, 15, 10, 20};
        
        for (int target : targets) {
            int index = binarySearch(arr, target);
            System.out.println("Searching for " + target + ": " + 
                (index != -1 ? "Found at index " + index : "Not found"));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
