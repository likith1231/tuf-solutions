# Print name N times using recursion

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Learn Basic Recursion | **Difficulty:** Easy

## Approach
Use a recursive function that takes a counter and target N. Base case: if counter exceeds N, return. Otherwise print the name, then call the function recursively with counter incremented by 1. This repeats the printing operation N times using the call stack instead of a loop.

## Complexity
- Time: O(N)
- Space: O(N)
