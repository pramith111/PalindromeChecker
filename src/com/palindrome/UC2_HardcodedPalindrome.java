package com.palindrome;

public class UC2_HardcodedPalindrome {

    public static void main(String[] args) {

        String word = "madam";
        String reversed = "";

        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        
        System.out.println("   UC2: Hardcoded Palindrome Check       ");
       
        System.out.println("   Input Word : " + word);

        if (word.equals(reversed)) {
            System.out.println("   Result     : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result     : " + word + " is NOT a palindrome!");
        }

      
    }
}
