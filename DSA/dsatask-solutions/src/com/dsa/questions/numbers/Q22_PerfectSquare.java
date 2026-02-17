package com.dsa.questions.numbers;

/**
 * Question 22: Check Perfect Square
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(1)
 * SPACE COMPLEXITY: O(1)
 */
public class Q22_PerfectSquare {
    
    public static boolean isPerfectSquare(int n) {
        if (n < 0) return false;
        
        int sqrt = (int) Math.sqrt(n);
        return sqrt * sqrt == n;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 22: Perfect Square ===\n");
        
        int[] tests = {0, 1, 4, 9, 16, 25, 20, 100, 121, 150};
        for (int num : tests) {
            System.out.println(num + " is " + (isPerfectSquare(num) ? "Perfect Square" : "NOT Perfect Square"));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
