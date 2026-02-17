package com.dsa.questions.numbers;

/**
 * Question 24: Find GCD (Greatest Common Divisor)
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(log min(a,b))
 * SPACE COMPLEXITY: O(1)
 */
public class Q24_GCD {
    
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        
        return a;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 24: GCD ===\n");
        
        int[][] tests = {{48, 18}, {100, 50}, {17, 19}, {54, 24}};
        for (int[] pair : tests) {
            System.out.println("GCD(" + pair[0] + ", " + pair[1] + ") = " + gcd(pair[0], pair[1]));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
