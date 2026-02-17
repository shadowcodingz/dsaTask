package com.dsa.questions.arrays;

/**
 * Question 8: Implement Bubble Sort
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays, Sorting
 * TIME COMPLEXITY: O(n²) - Nested loops, worst case
 * SPACE COMPLEXITY: O(1) - In-place sorting, no extra space
 */
public class Q08_BubbleSort {
    
    public static void bubbleSort(int[] arr) {
        // Edge case: null or single element array doesn't need sorting
        if (arr == null || arr.length <= 1) {
            return;  // Exit early to avoid unnecessary work
        }
        
        // Store array length for readability
        int n = arr.length;
        
        // Outer loop: controls number of passes
        // We need n-1 passes because after n-1 passes, all elements are sorted
        for (int i = 0; i < n - 1; i++) {
            // Optimization: Track if any swap happened in this pass
            // If no swaps, array is already sorted - we can exit early
            boolean swapped = false;
            
            // Inner loop: compares adjacent elements
            // We use n-i-1 because after each pass, the largest element "bubbles" to the end
            // So we don't need to check the last i elements (they're already in place)
            for (int j = 0; j < n - i - 1; j++) {
                // Compare adjacent elements
                // If left element is greater than right, they're in wrong order
                if (arr[j] > arr[j + 1]) {
                    // Swap the elements using temporary variable
                    // Step 1: Store arr[j] in temp
                    int temp = arr[j];
                    // Step 2: Move arr[j+1] to arr[j]
                    arr[j] = arr[j + 1];
                    // Step 3: Move temp (original arr[j]) to arr[j+1]
                    arr[j + 1] = temp;
                    
                    // Mark that we made a swap
                    swapped = true;
                }
            }
            
            // Optimization: If no swaps occurred, array is sorted
            // Break early to save unnecessary iterations
            if (!swapped) break;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 8: Bubble Sort ===\n");
        
        // Test case: Unsorted array
        int[] test1 = {64, 34, 25, 12, 22, 11, 90};
        System.out.println("Before: [64, 34, 25, 12, 22, 11, 90]");
        bubbleSort(test1);  // Sort in-place (modifies original array)
        System.out.print("After:  [");
        for (int i = 0; i < test1.length; i++) {
            System.out.print(test1[i] + (i < test1.length - 1 ? ", " : ""));
        }
        System.out.println("]\nExpected: [11, 12, 22, 25, 34, 64, 90]\n");
        
        System.out.println("All tests completed!");
    }
}
