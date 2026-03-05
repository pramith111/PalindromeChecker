package com.palindrome;

public class UC8_LinkedListChecker {

    // Node class for Singly Linked List
    static class Node {
        char data;
        Node next;

        Node(char data) {
            this.data = data;
            this.next = null;
        }
    }

    // Method to check palindrome using linked list
    public static boolean isPalindrome(String word) {

        // Step 1: Build linked list from string
        Node head = null;
        Node tail = null;

        for (int i = 0; i < word.length(); i++) {
            Node newNode = new Node(word.charAt(i));
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        // Step 2: Find middle using slow & fast pointer
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Step 3: Reverse second half
        Node prev = null;
        Node curr = slow;

        while (curr != null) {
            Node nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }

        // Step 4: Compare both halves
        Node left  = head;
        Node right = prev;

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left  = left.next;
            right = right.next;
        }

        return true;
    }

    public static void main(String[] args) {

        String word = "racecar";

        
        System.out.println("   UC8: Palindrome Check - Linked List   ");
      
        System.out.println("   Input Word : " + word);
       
        System.out.println("   Step 1: Build linked list from string");
        System.out.println("   Step 2: Find middle using slow & fast pointer");
        System.out.println("   Step 3: Reverse second half in place");
        System.out.println("   Step 4: Compare both halves");
   

        if (isPalindrome(word)) {
            System.out.println("   Result : " + word + " IS a palindrome!");
        } else {
            System.out.println("   Result : " + word + " is NOT a palindrome!");
        }

      
    }
}
