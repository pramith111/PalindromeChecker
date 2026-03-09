package com.palindrome;

public interface PalindromeStrategy {
    boolean check(String word);
    String getStrategyName();
}