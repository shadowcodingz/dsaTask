package com.dsa.questions.strings;

/**
 * Question 3: Reverse a Given String
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * 
 * PROBLEM DESCRIPTION:
 * Given a string, reverse it and return the reversed string.
 * 
 * Example:
 * Input: "hello"
 * Output: "olleh"
 * 
 * HINTS:
 * 1. Use StringBuilder's reverse() method (easiest)
 * 2. Or use two-pointer technique with char array
 * 3. Or build new string by iterating from end to start
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q03_ReverseString {
    
    public static String reverseString(String str) {
        // TODO: Implement this method
        // Step 1: Check if string is null or empty
        // Step 2: Create StringBuilder with the string
        // Step 3: Call reverse() method
        // Step 4: Convert back to string and return
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 3: Reverse a String ===\n");
        
        System.out.println("Test 1: \"hello\"");
        System.out.println("Result: \"" + reverseString("hello") + "\"");
        System.out.println("Expected: \"olleh\"");
        System.out.println();
        
        System.out.println("Test 2: \"racecar\"");
        System.out.println("Result: \"" + reverseString("racecar") + "\"");
        System.out.println("Expected: \"racecar\"");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
