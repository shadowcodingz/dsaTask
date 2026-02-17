package com.dsa.questions.arrays;

/**
 * Question 2: Count Even and Odd Numbers in an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays
 * TIME COMPLEXITY: O(n) - Single pass through array
 * SPACE COMPLEXITY: O(1) - Only using two counter variables
 */
public class Q02_CountEvenOdd {
    
    // Inner class to hold both counts together
    // This is better than returning an array because it's more readable and type-safe
    public static class CountResult {
        public int evenCount;
        public int oddCount;
        
        // Constructor to initialize both counts
        public CountResult(int evenCount, int oddCount) {
            this.evenCount = evenCount;
            this.oddCount = oddCount;
        }
        
        // Override toString for easy printing
        // This allows us to print the object directly
        @Override
        public String toString() {
            return "Even: " + evenCount + ", Odd: " + oddCount;
        }
    }
    
    public static CountResult countEvenOdd(int[] arr) {
        // Handle edge case: null or empty array
        // Return zeros instead of throwing exception (graceful handling)
        if (arr == null || arr.length == 0) {
            return new CountResult(0, 0);
        }
        
        // Initialize counters to zero
        // These will track how many even and odd numbers we find
        int evenCount = 0;
        int oddCount = 0;
        
        // Enhanced for loop - cleaner syntax when we don't need index
        // Iterates through each element in the array
        for (int num : arr) {
            // Modulo operator (%) gives remainder when dividing by 2
            // Even numbers: remainder is 0 (divisible by 2)
            // Odd numbers: remainder is 1 or -1 (not divisible by 2)
            if (num % 2 == 0) {
                evenCount++;  // Increment even counter
            } else {
                oddCount++;   // Increment odd counter
            }
        }
        
        // Return both counts wrapped in CountResult object
        return new CountResult(evenCount, oddCount);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 2: Count Even and Odd Numbers ===\n");
        
        // Test case 1: Mix of even and odd numbers
        int[] test1 = {1, 2, 3, 4, 5, 6};
        System.out.println("Test 1: [1, 2, 3, 4, 5, 6]");
        System.out.println("Result: " + countEvenOdd(test1));
        System.out.println("Expected: Even: 3, Odd: 3\n");
        
        // Test case 2: All even numbers
        // Tests if odd count stays at 0
        int[] test2 = {2, 4, 6, 8};
        System.out.println("Test 2: [2, 4, 6, 8]");
        System.out.println("Result: " + countEvenOdd(test2));
        System.out.println("Expected: Even: 4, Odd: 0\n");
        
        // Test case 3: Mix with negative numbers and zero
        // Zero is even (0 % 2 == 0), negative numbers work same as positive
        int[] test3 = {-2, -1, 0, 1, 2};
        System.out.println("Test 3: [-2, -1, 0, 1, 2]");
        System.out.println("Result: " + countEvenOdd(test3));
        System.out.println("Expected: Even: 3, Odd: 2\n");
        
        System.out.println("All tests completed!");
    }
}
