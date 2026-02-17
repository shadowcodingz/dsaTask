package com.dsa.questions.datastructures;

import java.util.Stack;

/**
 * Question 28: Queue Using Two Stacks
 * 
 * DIFFICULTY: Medium
 * CATEGORY: Data Structures
 * TIME COMPLEXITY: Amortized O(1)
 * SPACE COMPLEXITY: O(n)
 */
public class Q28_QueueUsingStacks {
    
    private Stack<Integer> stack1;
    private Stack<Integer> stack2;
    
    public Q28_QueueUsingStacks() {
        stack1 = new Stack<>();
        stack2 = new Stack<>();
    }
    
    public void enqueue(int value) {
        stack1.push(value);
    }
    
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        
        return stack2.pop();
    }
    
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        
        if (stack2.isEmpty()) {
            while (!stack1.isEmpty()) {
                stack2.push(stack1.pop());
            }
        }
        
        return stack2.peek();
    }
    
    public boolean isEmpty() {
        return stack1.isEmpty() && stack2.isEmpty();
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
