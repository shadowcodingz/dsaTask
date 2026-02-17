package com.dsa.questions.strings;

/**
 * Question 7: Check if String is Palindrome
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q07_CheckPalindrome {
    
    public static boolean isPalindrome(String str) {
        int left = 0;
        int right = str.length() - 1;
        
        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 7: Check Palindrome ===\n");
        
        System.out.println("Test 1: \"racecar\"");
        System.out.println("Result: " + isPalindrome("racecar"));
        System.out.println("Expected: true\n");
        
        System.out.println("Test 2: \"hello\"");
        System.out.println("Result: " + isPalindrome("hello"));
        System.out.println("Expected: false\n");
        
        System.out.println("All tests completed!");
    }
}
