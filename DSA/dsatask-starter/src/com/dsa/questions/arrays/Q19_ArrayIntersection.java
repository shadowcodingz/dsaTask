package com.dsa.questions.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * Question 19: Find the Intersection of Two Arrays
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays, HashSet
 * 
 * PROBLEM DESCRIPTION:
 * Find common elements between two arrays.
 * 
 * Example:
 * Input: arr1 = [1, 2, 3, 4], arr2 = [3, 4, 5, 6]
 * Output: [3, 4]
 * 
 * HINTS:
 * 1. Use HashSet to store elements from first array
 * 2. Loop through second array and check if element exists in set
 * 3. Add common elements to result
 * 
 * TIME COMPLEXITY: O(n + m)
 * SPACE COMPLEXITY: O(n)
 */
public class Q19_ArrayIntersection {
    
    public static int[] findIntersection(int[] arr1, int[] arr2) {
        // TODO: Implement this method
        // Step 1: Create HashSet and add all elements from arr1
        // Step 2: Create another set for result
        // Step 3: Loop through arr2, if element in first set, add to result set
        // Step 4: Convert result set to array and return
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 19: Array Intersection ===\n");
        
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};
        int[] result = findIntersection(arr1, arr2);
        System.out.println("Test 1: arr1=[1,2,3,4], arr2=[3,4,5,6]");
        System.out.print("Result: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + (i < result.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [3, 4] (order may vary)");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
