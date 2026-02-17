package com.dsa.questions.datastructures;

/**
 * Question 27: Stack Using Array
 * 
 * DIFFICULTY: Easy-Medium
 * CATEGORY: Data Structures
 * TIME COMPLEXITY: O(1) for all operations
 * SPACE COMPLEXITY: O(n)
 */
public class Q27_StackUsingArray {
    
    private int[] arr;
    private int top;
    private int capacity;
    
    public Q27_StackUsingArray(int size) {
        arr = new int[size];
        capacity = size;
        top = -1;
    }
    
    public void push(int value) {
        if (isFull()) {
            throw new RuntimeException("Stack overflow");
        }
        arr[++top] = value;
    }
    
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack underflow");
        }
        return arr[top--];
    }
    
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty");
        }
        return arr[top];
    }
    
    public boolean isEmpty() {
        return top == -1;
    }
    
    public boolean isFull() {
        return top == capacity - 1;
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
