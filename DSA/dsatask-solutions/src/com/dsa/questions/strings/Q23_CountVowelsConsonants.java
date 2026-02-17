package com.dsa.questions.strings;

/**
 * Question 23: Count Vowels and Consonants
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Strings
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
        int vowelCount = 0;
        int consonantCount = 0;
        
        for (char c : str.toCharArray()) {
            if (Character.isLetter(c)) {
                char lower = Character.toLowerCase(c);
                if (lower == 'a' || lower == 'e' || lower == 'i' || 
                    lower == 'o' || lower == 'u') {
                    vowelCount++;
                } else {
                    consonantCount++;
                }
            }
        }
        
        return new CountResult(vowelCount, consonantCount);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 23: Count Vowels and Consonants ===\n");
        
        System.out.println("Test 1: \"Hello World\"");
        System.out.println("Result: " + countVowelsAndConsonants("Hello World"));
        System.out.println("Expected: Vowels: 3, Consonants: 7\n");
        
        System.out.println("Test 2: \"aeiou\"");
        System.out.println("Result: " + countVowelsAndConsonants("aeiou"));
        System.out.println("Expected: Vowels: 5, Consonants: 0\n");
        
        System.out.println("All tests completed!");
    }
}
