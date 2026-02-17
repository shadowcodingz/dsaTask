package com.dsa.questions.numbers;

/**
 * Question 25: Binary to Decimal Conversion
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Numbers
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q25_BinaryToDecimal {
    
    public static int binaryToDecimal(String binary) {
        int decimal = 0;
        int power = 0;
        
        for (int i = binary.length() - 1; i >= 0; i--) {
            if (binary.charAt(i) == '1') {
                decimal += Math.pow(2, power);
            }
            power++;
        }
        
        return decimal;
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
