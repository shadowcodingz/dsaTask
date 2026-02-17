package com.dsa.questions.datastructures;

/**
 * Question 21: Binary Search
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Data Structures, Algorithms
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q21_BinarySearch {
    
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            
            if (arr[mid] == target) {
                return mid;
            } else if (arr[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return -1;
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
