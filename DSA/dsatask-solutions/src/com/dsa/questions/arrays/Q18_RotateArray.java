package com.dsa.questions.arrays;

/**
 * Question 18: Rotate Array Left by K Steps
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Arrays
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q18_RotateArray {
    
    public static void rotateLeft(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        
        reverse(arr, 0, k - 1);
        reverse(arr, k, n - 1);
        reverse(arr, 0, n - 1);
    }
    
    private static void reverse(int[] arr, int start, int end) {
        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 18: Rotate Array ===\n");
        
        int[] test1 = {1, 2, 3, 4, 5};
        System.out.println("Before: [1, 2, 3, 4, 5], K=2");
        rotateLeft(test1, 2);
        System.out.print("After:  [");
        for (int i = 0; i < test1.length; i++) {
            System.out.print(test1[i] + (i < test1.length - 1 ? ", " : ""));
        }
        System.out.println("]\nExpected: [3, 4, 5, 1, 2]\n");
        
        System.out.println("All tests completed!");
    }
}
