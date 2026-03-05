package com.palindrome;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class UC6_QueueStack {

    public static void main(String[] args) {

        String word = "radar";

        // Load characters into Queue (FIFO) and Stack (LIFO)
        Queue<Character> queue = new LinkedList<>();
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < word.length(); i++) {
            queue.add(word.charAt(i));
            stack.push(word.charAt(i));
        }

     
        System.out.println("   UC6: Palindrome Check - Queue + Stack ");
     
        System.out.println("   Input Word : " + word);
      

        // Compare dequeue (FIFO) vs pop (LIFO)
        boolean isPalindrome = true;

        while (!queue.isEmpty()) {
            char fromQueue = queue.poll();
            char fromStack = stack.pop();

            System.out.println("   Queue(front): " + fromQueue + 
                               "  |  Stack(top): " + fromStack);

            if (fromQueue != fromStack) {
                isPalindrome = false;
            }
        }

      

        if (isPalindrome) {
            System.out.println("   Result : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result : " + word + " is NOT a palindrome!");
        }

        
    }
}
