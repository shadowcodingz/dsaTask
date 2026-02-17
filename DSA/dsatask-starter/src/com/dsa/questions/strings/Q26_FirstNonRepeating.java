package com.dsa.questions.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Question 26: Find the First Non-Repeating Character
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Strings
 * 
 * PROBLEM DESCRIPTION:
 * Find the first character that appears only once in the string.
 * 
 * Example:
 * Input: "leetcode"
 * Output: 'l'
 * 
 * HINTS:
 * 1. Use HashMap to count character frequencies
 * 2. Make two passes: first to count, second to find first with count 1
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(k) where k is unique characters
 */
public class Q26_FirstNonRepeating {
    
    public static char findFirstNonRepeating(String str) {
        // TODO: Implement this method
        // Step 1: Create HashMap<Character, Integer>
        // Step 2: First pass: count frequency of each character
        // Step 3: Second pass: iterate through string again
        // Step 4: Return first character with frequency 1
        // Step 5: If none found, return '\0'
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 26: First Non-Repeating Character ===\n");
        
        System.out.println("Test 1: \"leetcode\"");
        System.out.println("Result: '" + findFirstNonRepeating("leetcode") + "'");
        System.out.println("Expected: 'l'");
        System.out.println();
        
        System.out.println("Test 2: \"aabbcc\"");
        char result = findFirstNonRepeating("aabbcc");
        System.out.println("Result: '" + (result == '\0' ? "none" : result) + "'");
        System.out.println("Expected: none");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
