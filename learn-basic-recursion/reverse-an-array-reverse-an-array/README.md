# Reverse an array

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Learn Basic Recursion | **Difficulty:** Easy

## Approach
Use recursion to reverse the array in place. A helper method takes the array along with two pointers, start and end. It swaps the elements at these pointers, then recursively calls itself with start+1 and end-1 until start >= end, at which point the recursion terminates. This effectively reverses the array without using any extra array storage.

## Complexity
- Time: O(N)
- Space: O(N) due to recursion stack
