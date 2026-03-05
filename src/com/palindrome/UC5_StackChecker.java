package com.palindrome;

import java.util.Stack;

public class UC5_StackChecker {

    public static void main(String[] args) {

        String word = "madam";

        // Push all characters into stack
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }

        // Pop characters and build reversed string
        String reversed = "";
        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }


        System.out.println("   UC5: Palindrome Check - Stack         ");
       
        System.out.println("   Input Word    : " + word);
        System.out.println("   Reversed Word : " + reversed);

        if (word.equals(reversed)) {
            System.out.println("   Result        : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result        : " + word + " is NOT a palindrome!");
        }

        System.out.println("==========================================");
    }
}

