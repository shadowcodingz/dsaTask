package com.dsa.questions.numbers;

/**
 * Question 17: Check if a Number is an Armstrong Number
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Armstrong number equals sum of its digits each raised to power of number of digits.
 * 
 * Example:
 * 153 = 1³ + 5³ + 3³ = 1 + 125 + 27 = 153
 * 
 * HINTS:
 * 1. First count number of digits
 * 2. Calculate sum of each digit raised to that power
 * 3. Compare with original number
 * 
 * TIME COMPLEXITY: O(log n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q17_ArmstrongNumber {
    
    public static boolean isArmstrong(int n) {
        // TODO: Implement this method
        // Step 1: Store original number
        // Step 2: Count digits using String.valueOf(n).length()
        // Step 3: Initialize sum = 0
        // Step 4: While n > 0, extract digit, add Math.pow(digit, digitCount) to sum
        // Step 5: Compare sum with original
        
        throw new UnsupportedOperationException("Not implemented yet");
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
