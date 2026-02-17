package com.dsa.questions.arrays;

/**
 * Question 2: Count Even and Odd Numbers in an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays
 * 
 * PROBLEM DESCRIPTION:
 * Given an array of integers, count how many numbers are even and how many are odd.
 * 
 * Example:
 * Input: [1, 2, 3, 4, 5, 6]
 * Output: Even: 3, Odd: 3
 * 
 * HINTS:
 * 1. Use the modulo operator (%) to check if a number is even or odd
 * 2. A number is even if number % 2 == 0
 * 3. A number is odd if number % 2 != 0
 * 4. Keep two counters: one for even, one for odd
 * 5. Loop through the array and increment the appropriate counter
 * 
 * KEY IDEAS:
 * - Modulo operator: Returns the remainder of division
 * - Even numbers: Divisible by 2 (remainder is 0)
 * - Odd numbers: Not divisible by 2 (remainder is 1 or -1)
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(1)
 */
public class Q02_CountEvenOdd {
    
    public static class CountResult {
        public int evenCount;
        public int oddCount;
        
        public CountResult(int evenCount, int oddCount) {
            this.evenCount = evenCount;
            this.oddCount = oddCount;
        }
        
        @Override
        public String toString() {
            return "Even: " + evenCount + ", Odd: " + oddCount;
        }
    }
    
    public static CountResult countEvenOdd(int[] arr) {
        // TODO: Implement this method
        // Step 1: Check if array is null or empty
        // Step 2: Initialize evenCount = 0, oddCount = 0
        // Step 3: Loop through array
        // Step 4: For each number, check if num % 2 == 0 (even) or not (odd)
        // Step 5: Increment appropriate counter
        // Step 6: Return new CountResult(evenCount, oddCount)
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 2: Count Even and Odd Numbers ===\n");
        
        int[] test1 = {1, 2, 3, 4, 5, 6};
        System.out.println("Test 1: [1, 2, 3, 4, 5, 6]");
        System.out.println("Expected: Even: 3, Odd: 3");
        System.out.println("Result: " + countEvenOdd(test1));
        System.out.println();
        
        int[] test2 = {2, 4, 6, 8};
        System.out.println("Test 2: [2, 4, 6, 8]");
        System.out.println("Expected: Even: 4, Odd: 0");
        System.out.println("Result: " + countEvenOdd(test2));
        System.out.println();
        
        int[] test3 = {1, 3, 5, 7};
        System.out.println("Test 3: [1, 3, 5, 7]");
        System.out.println("Expected: Even: 0, Odd: 4");
        System.out.println("Result: " + countEvenOdd(test3));
        System.out.println();
        
        int[] test4 = {-2, -1, 0, 1, 2};
        System.out.println("Test 4: [-2, -1, 0, 1, 2]");
        System.out.println("Expected: Even: 3, Odd: 2");
        System.out.println("Result: " + countEvenOdd(test4));
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
