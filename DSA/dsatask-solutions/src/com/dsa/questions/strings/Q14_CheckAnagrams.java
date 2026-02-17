package com.dsa.questions.strings;

import java.util.Arrays;

/**
 * Question 14: Check if Two Strings are Anagrams
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * TIME COMPLEXITY: O(n log n)
 * SPACE COMPLEXITY: O(n)
 */
public class Q14_CheckAnagrams {
    
    public static boolean areAnagrams(String str1, String str2) {
        if (str1.length() != str2.length()) {
            return false;
        }
        
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();
        
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        return Arrays.equals(arr1, arr2);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 14: Check Anagrams ===\n");
        
        System.out.println("Test 1: \"listen\" and \"silent\"");
        System.out.println("Result: " + areAnagrams("listen", "silent"));
        System.out.println("Expected: true\n");
        
        System.out.println("Test 2: \"hello\" and \"world\"");
        System.out.println("Result: " + areAnagrams("hello", "world"));
        System.out.println("Expected: false\n");
        
        System.out.println("All tests completed!");
    }
}
