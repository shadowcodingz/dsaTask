package com.dsa.questions.arrays;

/**
 * Question 8: Implement Bubble Sort
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays, Sorting
 * 
 * PROBLEM DESCRIPTION:
 * Implement the bubble sort algorithm to sort an array in ascending order.
 * 
 * Example:
 * Input: [64, 34, 25, 12, 22, 11, 90]
 * Output: [11, 12, 22, 25, 34, 64, 90]
 * 
 * HINTS:
 * 1. Use nested loops: outer loop for passes, inner loop for comparisons
 * 2. Compare adjacent elements and swap if they're in wrong order
 * 3. After each pass, the largest element "bubbles" to the end
 * 4. Optimization: Use a flag to detect if array is already sorted
 * 
 * TIME COMPLEXITY: O(n²)
 * SPACE COMPLEXITY: O(1)
 */
public class Q08_BubbleSort {
    
    public static void bubbleSort(int[] arr) {
        // TODO: Implement this method
        // Step 1: Get array length
        // Step 2: Outer loop: for i = 0 to n-1
        // Step 3: Inner loop: for j = 0 to n-i-1
        // Step 4: If arr[j] > arr[j+1], swap them
        // Step 5: (Optional) Add optimization with swapped flag
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 8: Bubble Sort ===\n");
        
        int[] test1 = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Test 1: Before: [64, 34, 25, 12, 22, 11, 90]");
        bubbleSort(test1);
        System.out.print("After: [");
        for (int i = 0; i < test1.length; i++) {
            System.out.print(test1[i] + (i < test1.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [11, 12, 22, 25, 34, 64, 90]");
        System.out.println();
        
        int[] test2 = {5, 1, 4, 2, 8};
        System.out.println("Test 2: Before: [5, 1, 4, 2, 8]");
        bubbleSort(test2);
        System.out.print("After: [");
        for (int i = 0; i < test2.length; i++) {
            System.out.print(test2[i] + (i < test2.length - 1 ? ", " : ""));
        }
        System.out.println("]");
        System.out.println("Expected: [1, 2, 4, 5, 8]");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
