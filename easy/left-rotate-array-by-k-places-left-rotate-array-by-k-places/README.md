# Left Rotate Array by K Places

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Easy | **Difficulty:** Easy

## Approach
Compute k mod n to handle k greater than array length. Use the reversal algorithm: reverse the first k elements, reverse the remaining n-k elements, then reverse the entire array to achieve a left rotation by k places in-place.

## Complexity
- Time: O(N)
- Space: O(1)
