package com.dsa.questions.strings;

/**
 * Question 7: Check if a String is a Palindrome
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * 
 * PROBLEM DESCRIPTION:
 * A palindrome reads the same forward and backward. Check if given string is palindrome.
 * 
 * Example:
 * Input: "racecar"
 * Output: true
 * 
 * HINTS:
 * 1. Use two-pointer technique
 * 2. Compare characters from both ends moving inward
 * 3. If any mismatch, return false
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q07_CheckPalindrome {
    
    public static boolean isPalindrome(String str) {
        // TODO: Implement this method
        // Step 1: Initialize left = 0, right = str.length() - 1
        // Step 2: While left < right
        // Step 3: If str.charAt(left) != str.charAt(right), return false
        // Step 4: Increment left, decrement right
        // Step 5: Return true
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 7: Check Palindrome ===\n");
        
        System.out.println("Test 1: \"racecar\"");
        System.out.println("Result: " + isPalindrome("racecar"));
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("Test 2: \"hello\"");
        System.out.println("Result: " + isPalindrome("hello"));
        System.out.println("Expected: false");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
