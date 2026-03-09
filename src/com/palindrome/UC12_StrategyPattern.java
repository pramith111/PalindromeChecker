package com.palindrome;

public class UC12_StrategyPattern {

    // Context class that uses a strategy
    static class PalindromeContext {
        private PalindromeStrategy strategy;

        // Inject strategy at runtime
        public void setStrategy(PalindromeStrategy strategy) {
            this.strategy = strategy;
        }

        public void executeStrategy(String word) {
            boolean result = strategy.check(word);
            System.out.println("   Strategy : " + strategy.getStrategyName());
            System.out.println("   Word     : " + word);
            System.out.println("   Result   : " + 
                (result ? word + " IS a palindrome!" : word + " is NOT a palindrome!"));
           
        }
    }

    public static void main(String[] args) {

      
        System.out.println("   UC12: Strategy Pattern Palindrome     ");
   

        String word = "racecar";

        PalindromeContext context = new PalindromeContext();

        // Use Stack Strategy
        context.setStrategy(new StackStrategy());
        context.executeStrategy(word);

        // Use Deque Strategy
        context.setStrategy(new DequeStrategy());
        context.executeStrategy(word);

        // Use Recursive Strategy
        context.setStrategy(new RecursiveStrategy());
        context.executeStrategy(word);

        // Test with non palindrome
        String word2 = "hello";
        System.out.println("   Switching word to: " + word2);
       

        context.setStrategy(new StackStrategy());
        context.executeStrategy(word2);

        
    }
}
