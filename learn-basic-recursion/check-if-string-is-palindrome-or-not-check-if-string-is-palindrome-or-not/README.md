# Check if String is Palindrome or Not

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Learn Basic Recursion | **Difficulty:** Easy

## Approach
Use recursion with two pointers (start and end indices). Compare characters at both ends; if they match, recursively check the substring moving inward. If a mismatch is found at any step, return false. The base case is when start >= end, which means the entire string has been checked and is a palindrome.

## Complexity
- Time: O(N)
- Space: O(N) due to recursion stack
