package com.dsa.questions.numbers;

/**
 * Question 25: Convert a Binary Number to Decimal
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * 
 * PROBLEM DESCRIPTION:
 * Convert a binary number (as string) to decimal.
 * 
 * Example:
 * Input: "1010"
 * Output: 10 (1×2³ + 0×2² + 1×2¹ + 0×2⁰)
 * 
 * HINTS:
 * 1. Process digits from right to left
 * 2. Multiply each digit by corresponding power of 2
 * 3. Sum all values
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q25_BinaryToDecimal {
    
    public static int binaryToDecimal(String binary) {
        // TODO: Implement this method
        // Step 1: Initialize decimal = 0, power = 0
        // Step 2: Loop from right to left (i = length-1 to 0)
        // Step 3: If binary.charAt(i) == '1', add Math.pow(2, power) to decimal
        // Step 4: Increment power
        // Step 5: Return decimal
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 25: Binary to Decimal ===\n");
        
        String[] tests = {"1010", "1111", "10000", "101010"};
        for (String binary : tests) {
            System.out.println(binary + " (binary) = " + binaryToDecimal(binary) + " (decimal)");
        }
        
        System.out.println("\nAll tests completed!");
    }
}
