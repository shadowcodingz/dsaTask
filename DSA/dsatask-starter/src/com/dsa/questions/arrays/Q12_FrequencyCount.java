package com.dsa.questions.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Question 12: Count Frequency of Each Element in an Array
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays, HashMap
 * 
 * PROBLEM DESCRIPTION:
 * Given an array, count how many times each element appears.
 * 
 * Example:
 * Input: [1, 2, 2, 3, 3, 3]
 * Output: {1=1, 2=2, 3=3}
 * 
 * HINTS:
 * 1. Use HashMap to store element as key and count as value
 * 2. Loop through array
 * 3. For each element, check if it exists in map
 * 4. If exists, increment count; if not, add with count 1
 * 5. Use getOrDefault() method for cleaner code
 * 
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(k) where k is number of unique elements
 */
public class Q12_FrequencyCount {
    
    public static Map<Integer, Integer> countFrequency(int[] arr) {
        // TODO: Implement this method
        // Step 1: Create a HashMap<Integer, Integer>
        // Step 2: Loop through array
        // Step 3: For each element, use map.put(element, map.getOrDefault(element, 0) + 1)
        // Step 4: Return the map
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 12: Count Frequency ===\n");
        
        int[] test1 = {1, 2, 2, 3, 3, 3};
        System.out.println("Test 1: [1, 2, 2, 3, 3, 3]");
        System.out.println("Result: " + countFrequency(test1));
        System.out.println("Expected: {1=1, 2=2, 3=3}");
        System.out.println();
        
        int[] test2 = {5, 5, 5, 5};
        System.out.println("Test 2: [5, 5, 5, 5]");
        System.out.println("Result: " + countFrequency(test2));
        System.out.println("Expected: {5=4}");
        System.out.println();
        
        System.out.println("All tests completed!");
    }
}
