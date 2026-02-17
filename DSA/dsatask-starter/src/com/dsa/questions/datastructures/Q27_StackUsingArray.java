package com.dsa.questions.datastructures;

/**
 * Question 27: Implement a Stack Using Arrays
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Data Structures
 * 
 * PROBLEM DESCRIPTION:
 * Implement a stack data structure using arrays.
 * Support: push, pop, peek, isEmpty, isFull
 * 
 * HINTS:
 * 1. Use array to store elements
 * 2. Use variable 'top' to track top element index
 * 3. Push: increment top, add element
 * 4. Pop: return element at top, decrement top
 * 
 * TIME COMPLEXITY: O(1) for all operations
 * SPACE COMPLEXITY: O(n)
 */
public class Q27_StackUsingArray {
    
    private int[] arr;
    private int top;
    private int capacity;
    
    public Q27_StackUsingArray(int size) {
        // TODO: Initialize the stack
        // Step 1: Create array of given size
        // Step 2: Set capacity = size
        // Step 3: Set top = -1 (empty stack)
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public void push(int value) {
        // TODO: Implement push
        // Step 1: Check if full, throw exception
        // Step 2: Increment top
        // Step 3: arr[top] = value
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public int pop() {
        // TODO: Implement pop
        // Step 1: Check if empty, throw exception
        // Step 2: Get value at top
        // Step 3: Decrement top
        // Step 4: Return value
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public int peek() {
        // TODO: Implement peek
        // Return arr[top] if not empty
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public boolean isEmpty() {
        // TODO: Return top == -1
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public boolean isFull() {
        // TODO: Return top == capacity - 1
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 27: Stack Using Array ===\n");
        
        Q27_StackUsingArray stack = new Q27_StackUsingArray(5);
        
        stack.push(10);
        stack.push(20);
        stack.push(30);
        
        System.out.println("Top element: " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("Is empty: " + stack.isEmpty());
        
        System.out.println("\nAll tests completed!");
    }
}
