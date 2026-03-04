package com.palindrome;

public class UC3_StringReverse {

    public static void main(String[] args) {

        String word = "racecar";
        String reversed = "";

        // Reverse the string using a loop
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed = reversed + word.charAt(i);
        }

        System.out.println("==========================================");
        System.out.println("   UC3: Palindrome Check - String Reverse ");
        System.out.println("==========================================");
        System.out.println("   Original String : " + word);
        System.out.println("   Reversed String : " + reversed);

        if (word.equals(reversed)) {
            System.out.println("   Result          : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result          : " + word + " is NOT a palindrome!");
        }

        System.out.println("==========================================");
    }
}
```

---

## ▶️ Run it in Eclipse
You should see:
```
==========================================
   UC3: Palindrome Check - String Reverse
==========================================
   Original String : racecar
   Reversed String : racecar
   Result          : racecar IS a palindrome!
==========================================