package com.dsa.questions.arrays;

/**
 * Question 13: Find the Missing Number (1 to N)
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Arrays, Mathematics
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q13_MissingNumber {
    
    public static int findMissingNumber(int[] arr) {
        int n = arr.length + 1;
        int expectedSum = n * (n + 1) / 2;
        
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }
        
        return expectedSum - actualSum;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 13: Find Missing Number ===\n");
        
        int[] test1 = {1, 2, 4, 5, 6};
        System.out.println("Test 1: [1, 2, 4, 5, 6]");
        System.out.println("Result: " + findMissingNumber(test1));
        System.out.println("Expected: 3\n");
        
        int[] test2 = {1, 2, 3, 4, 6, 7, 8};
        System.out.println("Test 2: [1, 2, 3, 4, 6, 7, 8]");
        System.out.println("Result: " + findMissingNumber(test2));
        System.out.println("Expected: 5\n");
        
        System.out.println("All tests completed!");
    }
}
