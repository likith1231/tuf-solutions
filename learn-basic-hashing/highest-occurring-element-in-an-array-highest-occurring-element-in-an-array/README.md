# Highest Occurring Element in an Array

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Learn Basic Hashing | **Difficulty:** Easy

## Approach
Traverse the array and use a HashMap to count the frequency of each element. Then iterate through the map to find the element with the maximum frequency; in case of a tie, return the smallest element among those with the highest frequency.

## Complexity
- Time: O(N)
- Space: O(N)
