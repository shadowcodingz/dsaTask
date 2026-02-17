package com.dsa.questions.datastructures;

import java.util.Stack;

/**
 * Question 28: Implement a Queue Using Two Stacks
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Data Structures
 * 
 * PROBLEM DESCRIPTION:
 * Implement a queue using two stacks.
 * Support: enqueue, dequeue, peek, isEmpty
 * 
 * HINTS:
 * 1. Use stack1 for enqueue, stack2 for dequeue
 * 2. Enqueue: push to stack1
 * 3. Dequeue: if stack2 empty, transfer all from stack1 to stack2, then pop
 * 
 * TIME COMPLEXITY: Amortized O(1)
 * SPACE COMPLEXITY: O(n)
 */
public class Q28_QueueUsingStacks {
    
    private Stack<Integer> stack1;
    private Stack<Integer> stack2;
    
    public Q28_QueueUsingStacks() {
        // TODO: Initialize both stacks
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public void enqueue(int value) {
        // TODO: Implement enqueue
        // Simply push to stack1
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public int dequeue() {
        // TODO: Implement dequeue
        // Step 1: If both stacks empty, throw exception
        // Step 2: If stack2 is empty, transfer all from stack1 to stack2
        // Step 3: Pop from stack2
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public int peek() {
        // TODO: Similar to dequeue but use peek() instead of pop()
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public boolean isEmpty() {
        // TODO: Return stack1.isEmpty() && stack2.isEmpty()
        
        throw new UnsupportedOperationException("Not implemented yet");
    }
    
    public static void main(String[] args) {
        System.out.println("=== Question 28: Queue Using Two Stacks ===\n");
        
        Q28_QueueUsingStacks queue = new Q28_QueueUsingStacks();
        
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        
        System.out.println("Front: " + queue.peek());
        System.out.println("Dequeued: " + queue.dequeue());
        System.out.println("Dequeued: " + queue.dequeue());
        
        System.out.println("\nAll tests completed!");
    }
}
