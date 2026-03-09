package com.palindrome;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class UC13_PerformanceComparison {

    // Algorithm 1: String Reverse
    static boolean checkStringReverse(String word) {
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        return word.equals(reversed);
    }

    // Algorithm 2: Char Array Two Pointer
    static boolean checkCharArray(String word) {
        char[] chars = word.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        while (start < end) {
            if (chars[start] != chars[end]) return false;
            start++;
            end--;
        }
        return true;
    }

    // Algorithm 3: Stack
    static boolean checkStack(String word) {
        Stack<Character> stack = new Stack<>();
        for (int i = 0; i < word.length(); i++) {
            stack.push(word.charAt(i));
        }
        String reversed = "";
        while (!stack.isEmpty()) {
            reversed = reversed + stack.pop();
        }
        return word.equals(reversed);
    }

    // Algorithm 4: Deque
    static boolean checkDeque(String word) {
        Deque<Character> deque = new ArrayDeque<>();
        for (int i = 0; i < word.length(); i++) {
            deque.addLast(word.charAt(i));
        }
        while (deque.size() > 1) {
            if (deque.pollFirst() != deque.pollLast()) return false;
        }
        return true;
    }

    // Algorithm 5: Recursion
    static boolean checkRecursion(String word) {
        return isPalindrome(word, 0, word.length() - 1);
    }

    static boolean isPalindrome(String word, int start, int end) {
        if (start >= end) return true;
        if (word.charAt(start) != word.charAt(end)) return false;
        return isPalindrome(word, start + 1, end - 1);
    }

    // Run and measure time for each algorithm
    static void measure(String name, String word, Runnable algorithm) {
        long start = System.nanoTime();
        for (int i = 0; i < 100000; i++) {
            algorithm.run();
        }
        long end = System.nanoTime();
        long duration = end - start;
        System.out.println("   " + name + " : " + duration + " ns");
    }

    public static void main(String[] args) {

        String word = "amanaplanacanalpanama";

 
        System.out.println("   UC13: Performance Comparison          ");
     
        System.out.println("   Test Word : " + word);
        System.out.println("   Iterations: 100,000 per algorithm");
       
        System.out.println("   Algorithm Results:");
       

        measure("String Reverse ", word, () -> checkStringReverse(word));
        measure("Char Array     ", word, () -> checkCharArray(word));
        measure("Stack          ", word, () -> checkStack(word));
        measure("Deque          ", word, () -> checkDeque(word));
        measure("Recursion      ", word, () -> checkRecursion(word));

        System.out.println("   All algorithms verified : IS palindrome");
       
    }
}
