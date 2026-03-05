package com.palindrome;

import java.util.ArrayDeque;
import java.util.Deque;

public class UC7_DequeChecker {

    public static void main(String[] args) {

        String word = "civic";

        // Insert all characters into Deque
        Deque<Character> deque = new ArrayDeque<>();

        for (int i = 0; i < word.length(); i++) {
            deque.addLast(word.charAt(i));
        }

        
        System.out.println("   UC7: Palindrome Check - Deque         ");
   
        System.out.println("   Input Word : " + word);
      

        // Compare front and rear elements
        boolean isPalindrome = true;

        while (deque.size() > 1) {
            char front = deque.pollFirst();
            char rear  = deque.pollLast();

            System.out.println("   Front: " + front + "  |  Rear: " + rear);

            if (front != rear) {
                isPalindrome = false;
                break;
            }
        }

        

        if (isPalindrome) {
            System.out.println("   Result : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result : " + word + " is NOT a palindrome!");
        }

    }
}
