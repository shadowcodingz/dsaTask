package com.dsa.questions.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * Question 15: Remove Duplicate Elements
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays, HashSet
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q15_RemoveDuplicates {
    
    public static int[] removeDuplicates(int[] arr) {
        Set<Integer> uniqueSet = new HashSet<>();
        
        for (int num : arr) {
            uniqueSet.add(num);
        }
        
        int[] result = new int[uniqueSet.size()];
        int index = 0;
        for (int num : uniqueSet) {
            result[index++] = num;
        }
        
        return result;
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
        System.out.println("]\nExpected: [1, 2, 3, 4, 5] (order may vary)\n");
        
        System.out.println("All tests completed!");
    }
}
