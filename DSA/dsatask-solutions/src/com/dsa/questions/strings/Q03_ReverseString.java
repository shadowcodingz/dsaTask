package com.dsa.questions.strings;

/**
 * Question 3: Reverse a String
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q03_ReverseString {
    
    public static String reverseString(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        
        return new StringBuilder(str).reverse().toString();
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 3: Reverse a String ===\n");
        
        System.out.println("Test 1: \"hello\"");
        System.out.println("Result: \"" + reverseString("hello") + "\"");
        System.out.println("Expected: \"olleh\"\n");
        
        System.out.println("Test 2: \"racecar\"");
        System.out.println("Result: \"" + reverseString("racecar") + "\"");
        System.out.println("Expected: \"racecar\"\n");
        
        System.out.println("All tests completed!");
    }
}
