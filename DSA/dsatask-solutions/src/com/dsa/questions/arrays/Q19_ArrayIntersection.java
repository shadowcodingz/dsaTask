package com.dsa.questions.arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * Question 19: Find Array Intersection
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays, HashSet
 * TIME COMPLEXITY: O(n + m)
 * SPACE COMPLEXITY: O(n)
 */
public class Q19_ArrayIntersection {
    
    public static int[] findIntersection(int[] arr1, int[] arr2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : arr1) {
            set1.add(num);
        }
        
        Set<Integer> resultSet = new HashSet<>();
        for (int num : arr2) {
            if (set1.contains(num)) {
                resultSet.add(num);
            }
        }
        
        int[] result = new int[resultSet.size()];
        int index = 0;
        for (int num : resultSet) {
            result[index++] = num;
        }
        
        return result;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 19: Array Intersection ===\n");
        
        int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};
        int[] result = findIntersection(arr1, arr2);
        
        System.out.println("arr1=[1,2,3,4], arr2=[3,4,5,6]");
        System.out.print("Result: [");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + (i < result.length - 1 ? ", " : ""));
        }
        System.out.println("]\nExpected: [3, 4] (order may vary)\n");
        
        System.out.println("All tests completed!");
    }
}
