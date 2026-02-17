package com.dsa.questions.numbers;

/**
 * Question 9: Sum of Digits
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q09_SumOfDigits {
    
    public static int sumOfDigits(int n) {
        n = Math.abs(n);
        int sum = 0;
        
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        
        return sum;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 9: Sum of Digits ===\n");
        
        int[] tests = {1234, 9876, 100, 0, -456};
        for (int num : tests) {
            System.out.println("Sum of digits of " + num + " = " + sumOfDigits(num));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
