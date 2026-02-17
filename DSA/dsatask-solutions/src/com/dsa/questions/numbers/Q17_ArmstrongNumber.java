package com.dsa.questions.numbers;

/**
 * Question 17: Check Armstrong Number
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q17_ArmstrongNumber {
    
    public static boolean isArmstrong(int n) {
        int original = n;
        int digitCount = String.valueOf(n).length();
        int sum = 0;
        
        while (n > 0) {
            int digit = n % 10;
            sum += Math.pow(digit, digitCount);
            n /= 10;
        }
        
        return sum == original;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 17: Armstrong Number ===\n");
        
        int[] tests = {0, 1, 153, 370, 371, 407, 1634, 9474, 123};
        for (int num : tests) {
            System.out.println(num + " is " + (isArmstrong(num) ? "Armstrong" : "NOT Armstrong"));
        }
        
        System.out.println("\nAll tests completed!");
    }
}
