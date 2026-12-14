# Move Zeros to End

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Easy | **Difficulty:** Easy

## Approach
Use two-pointer technique: maintain an index to track the position where the next non-zero element should be placed. Iterate through the array, and whenever a non-zero element is found, swap it with the element at the tracked index, then increment the index. This moves all non-zero elements to the front while preserving their relative order, pushing zeros to the end.

## Complexity
- Time: O(N)
- Space: O(1)
