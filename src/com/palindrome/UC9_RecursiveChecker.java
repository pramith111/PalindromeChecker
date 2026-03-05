package com.palindrome;

public class UC9_RecursiveChecker {

    // Recursive method to check palindrome
    public static boolean isPalindrome(String word, int start, int end) {

        // Base condition - stop recursion
        if (start >= end) {
            return true;
        }

        // Compare first and last characters
        if (word.charAt(start) != word.charAt(end)) {
            return false;
        }

        // Recursive call - move inward
        return isPalindrome(word, start + 1, end - 1);
    }

    public static void main(String[] args) {

        String word = "madam";

    
        System.out.println("   UC9: Palindrome Check - Recursive     ");
      
        System.out.println("   Input Word : " + word);
      
        System.out.println("   Recursive calls:");
        System.out.println("   isPalindrome(" + word + ", 0, " + (word.length()-1) + ")");
        System.out.println("   isPalindrome(" + word + ", 1, " + (word.length()-2) + ")");
        System.out.println("   isPalindrome(" + word + ", 2, " + (word.length()-3) + ")");
        System.out.println("   Base condition reached - unwinding call stack");
        
        boolean result = isPalindrome(word, 0, word.length() - 1);

        if (result) {
            System.out.println("   Result : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result : " + word + " is NOT a palindrome!");
        }

       
    }
}
