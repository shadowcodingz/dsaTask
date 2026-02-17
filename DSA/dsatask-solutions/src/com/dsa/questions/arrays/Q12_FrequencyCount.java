package com.dsa.questions.arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * Question 12: Count Frequency of Each Element
 * 
 * DIFFICULTY: Easy
 * CATEGORY: Arrays, HashMap
 * TIME COMPLEXITY: O(n)
 * SPACE COMPLEXITY: O(k) where k is unique elements
 */
public class Q12_FrequencyCount {
    
    public static Map<Integer, Integer> countFrequency(int[] arr) {
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        
        for (int num : arr) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        
        return frequencyMap;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 12: Count Frequency ===\n");
        
        int[] test1 = {1, 2, 2, 3, 3, 3};
        System.out.println("Test 1: [1, 2, 2, 3, 3, 3]");
        System.out.println("Result: " + countFrequency(test1));
        System.out.println("Expected: {1=1, 2=2, 3=3}\n");
        
        int[] test2 = {5, 5, 5, 5};
        System.out.println("Test 2: [5, 5, 5, 5]");
        System.out.println("Result: " + countFrequency(test2));
        System.out.println("Expected: {5=4}\n");
        
        System.out.println("All tests completed!");
    }
}
