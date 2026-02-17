package com.dsa.questions.strings;

import java.util.HashMap;
import java.util.Map;

/**
 * Question 26: Find First Non-Repeating Character
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Strings
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(k) where k is unique characters
 */
public class Q26_FirstNonRepeating {
    
    public static char findFirstNonRepeating(String str) {
        Map<Character, Integer> frequencyMap = new HashMap<>();
        
        for (char c : str.toCharArray()) {
            frequencyMap.put(c, frequencyMap.getOrDefault(c, 0) + 1);
        }
        
        for (char c : str.toCharArray()) {
            if (frequencyMap.get(c) == 1) {
                return c;
            }
        }
        
        return '\0';
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 26: First Non-Repeating Character ===\n");
        
        System.out.println("Test 1: \"leetcode\"");
        System.out.println("Result: '" + findFirstNonRepeating("leetcode") + "'");
        System.out.println("Expected: 'l'\n");
        
        System.out.println("Test 2: \"aabbcc\"");
        char result = findFirstNonRepeating("aabbcc");
        System.out.println("Result: '" + (result == '\0' ? "none" : result) + "'");
        System.out.println("Expected: none\n");
        
        System.out.println("All tests completed!");
    }
}
