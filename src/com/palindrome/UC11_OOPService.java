package com.palindrome;

public class UC11_OOPService {

    public static void main(String[] args) {

        
        System.out.println("   UC11: OOP Palindrome Service          ");
      

        // Test 1
        PalindromeChecker checker1 = new PalindromeChecker("madam");
        System.out.println("   Word : " + checker1.getWord());
      
        checker1.displayResult("String Reverse", checker1.checkUsingStringReverse());
        checker1.displayResult("Char Array    ", checker1.checkUsingCharArray());
        checker1.displayResult("Stack         ", checker1.checkUsingStack());
        checker1.displayResult("Recursion     ", checker1.checkUsingRecursion());


        // Test 2
        PalindromeChecker checker2 = new PalindromeChecker("hello");
        System.out.println("   Word : " + checker2.getWord());
       
        checker2.displayResult("String Reverse", checker2.checkUsingStringReverse());
        checker2.displayResult("Char Array    ", checker2.checkUsingCharArray());
        checker2.displayResult("Stack         ", checker2.checkUsingStack());
        checker2.displayResult("Recursion     ", checker2.checkUsingRecursion());

        
    }
}