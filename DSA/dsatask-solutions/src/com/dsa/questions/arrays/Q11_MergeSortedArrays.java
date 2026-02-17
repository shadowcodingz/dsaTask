package com.dsa.questions.arrays;

/**
 * Question 11: Merge Two Sorted Arrays
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays
 * TIME COMPLEXITY: O(n + m)
 * SPACE COMPLEXITY: O(n + m)
 */
public class Q11_MergeSortedArrays {
    
    public static int[] mergeSortedArrays(int[] arr1, int[] arr2) {
        int n1 = arr1.length;
        int n2 = arr2.length;
        int[] result = new int[n1 + n2];
        
        int i = 0, j = 0, k = 0;
        
        while (i < n1 && j < n2) {
            if (arr1[i] <= arr2[j]) {
                result[k++] = arr1[i++];
            } else {
                result[k++] = arr2[j++];
            }
        }
        
        while (i < n1) {
            result[k++] = arr1[i++];
        }
        
        while (j < n2) {
            result[k++] = arr2[j++];
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 11: Merge Two Sorted Arrays ===\n");
        
        int[] arr1 = {1, 3, 5, 7};
        int[] arr2 = {2, 4, 6, 8};
        int[] result = mergeSortedArrays(arr1, arr2);
        
        System.out.print("Result: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + (i < result.length - 1 ? ", " : ""));
        }
        System.out.println("]\nExpected: [1, 2, 3, 4, 5, 6, 7, 8]\n");
        
        System.out.println("All tests completed!");
    }
}
