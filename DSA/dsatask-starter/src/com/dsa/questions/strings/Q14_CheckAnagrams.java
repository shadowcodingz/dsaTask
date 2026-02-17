package com.dsa.questions.strings;

import java.util.Arrays;

/**
 * Question 14: Check if Two Strings are Anagrams
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * 
 * PROBLEM DESCRIPTION:
 * Two strings are anagrams if they contain same characters with same frequencies.
 * 
 * Example:
 * Input: "listen", "silent"
 * Output: true
 * 
 * HINTS:
 * 1. Sort both strings and compare (easiest)
 * 2. Or use frequency array/HashMap
 * 3. Check lengths first
 * 
 * TIME COMPLEXITY: O(n log n) for sorting
 * SPACE COMPLEXITY: O(n)
 */
public class Q14_CheckAnagrams {
    
    public static boolean areAnagrams(String str1, String str2) {
        // TODO: Implement this method
        // Step 1: Check if lengths are equal
        // Step 2: Convert both strings to char arrays
        // Step 3: Sort both arrays using Arrays.sort()
        // Step 4: Compare sorted arrays using Arrays.equals()
        // Step 5: Return result
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 14: Check Anagrams ===\n");
        
        System.out.println("Test 1: \"listen\" and \"silent\"");
        System.out.println("Result: " + areAnagrams("listen", "silent"));
        System.out.println("Expected: true");
        System.out.println();
        
        System.out.println("Test 2: \"hello\" and \"world\"");
        System.out.println("Result: " + areAnagrams("hello", "world"));
        System.out.println("Expected: false");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
