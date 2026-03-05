package com.palindrome;

public class UC10_CaseInsensitive {

    public static boolean isPalindrome(String word) {

        // Step 1: Normalize - remove spaces and convert to lowercase
        String normalized = word.replaceAll("\\s+", "").toLowerCase();

        // Step 2: Two pointer comparison
        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {

        String[] testWords = {
            "Madam",
            "Race Car",
            "Never Odd Or Even",
            "Hello",
            "A man a plan a canal Panama"
        };

        
        System.out.println("  UC10: Case-Insensitive Palindrome Check ");
       

        for (String word : testWords) {
            String normalized = word.replaceAll("\\s+", "").toLowerCase();

          
            System.out.println("   Input      : " + word);
            System.out.println("   Normalized : " + normalized);

            if (isPalindrome(word)) {
                System.out.println("   Result     : IS a palindrome!");
            } else {
                System.out.println("   Result     : is NOT a palindrome!");
            }
        }

    }
}
