package com.dsa.questions.strings;

/**
 * Question 23: Count Vowels and Consonants in a String
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
 * 
 * PROBLEM DESCRIPTION:
 * Count vowels and consonants in a string. Ignore non-alphabetic characters.
 * 
 * Example:
 * Input: "Hello World"
 * Output: Vowels: 3, Consonants: 7
 * 
 * HINTS:
 * 1. Check if character is letter using Character.isLetter()
 * 2. Check if vowel: a, e, i, o, u (case-insensitive)
 * 3. Use counters for vowels and consonants
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q23_CountVowelsConsonants {
    
    public static class CountResult {
        public int vowelCount;
        public int consonantCount;
        
        public CountResult(int vowelCount, int consonantCount) {
            this.vowelCount = vowelCount;
            this.consonantCount = consonantCount;
        }
        
        @Override
        public String toString() {
            return "Vowels: " + vowelCount + ", Consonants: " + consonantCount;
        }
    }
    
    public static CountResult countVowelsAndConsonants(String str) {
        // TODO: Implement this method
        // Step 1: Initialize vowelCount = 0, consonantCount = 0
        // Step 2: Loop through each character
        // Step 3: Check if Character.isLetter(c)
        // Step 4: Convert to lowercase
        // Step 5: Check if vowel (a,e,i,o,u), increment appropriate counter
        // Step 6: Return new CountResult
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 23: Count Vowels and Consonants ===\n");
        
        System.out.println("Test 1: \"Hello World\"");
        System.out.println("Result: " + countVowelsAndConsonants("Hello World"));
        System.out.println("Expected: Vowels: 3, Consonants: 7");
        System.out.println();
        
        System.out.println("Test 2: \"aeiou\"");
        System.out.println("Result: " + countVowelsAndConsonants("aeiou"));
        System.out.println("Expected: Vowels: 5, Consonants: 0");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
