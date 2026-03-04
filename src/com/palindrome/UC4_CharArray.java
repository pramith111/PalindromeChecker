package com.palindrome;

public class UC4_CharArray {

    public static void main(String[] args) {

        String word = "level";

        
        char[] chars = word.toCharArray();

        
        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

       
        System.out.println("   UC4: Palindrome Check - Char Array    ");
       
        System.out.println("   Input Word : " + word);
        System.out.println("   Char Array : " + java.util.Arrays.toString(chars));

        if (isPalindrome) {
            System.out.println("   Result     : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result     : " + word + " is NOT a palindrome!");
        }

       
    }
}
