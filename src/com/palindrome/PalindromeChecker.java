package com.palindrome;

import java.util.Stack;

public class PalindromeChecker {

    private String word;

    // Constructor
    public PalindromeChecker(String word) {
        this.word = word;
    }

    // Getter
    public String getWord() {
        return word;
    }

    // Method 1: Check using String reverse
    public boolean checkUsingStringReverse() {
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }
        return word.equals(reversed);
    }

    // Method 2: Check using Char Array
    public boolean checkUsingCharArray() {
        char[] chars = word.toCharArray();
        int start = 0;
        int end = chars.length - 1;
        while (start < end) {
            if (chars[start] != chars[end]) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    // Method 3: Check using Stack
    public boolean checkUsingStack() {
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

    // Method 4: Check using Recursion
    public boolean checkUsingRecursion() {
        return isPalindromeRecursive(word, 0, word.length() - 1);
    }

    private boolean isPalindromeRecursive(String str, int start, int end) {
        if (start >= end) return true;
        if (str.charAt(start) != str.charAt(end)) return false;
        return isPalindromeRecursive(str, start + 1, end - 1);
    }

    // Display result
    public void displayResult(String methodName, boolean result) {
        System.out.println("   " + methodName + " : " + 
            (result ? word + " IS a palindrome!" : word + " is NOT a palindrome!"));
    }
}