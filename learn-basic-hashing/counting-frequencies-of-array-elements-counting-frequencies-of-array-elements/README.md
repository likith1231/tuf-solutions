# Counting Frequencies of Array Elements

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Learn Basic Hashing | **Difficulty:** Easy

## Approach
Use a HashMap to store each array element as a key and its count as the value. Traverse the array once, and for each element increment its count in the map (initializing to 1 if not present). Finally, iterate through the map to display or return the frequency of each distinct element.

## Complexity
- Time: O(N)
- Space: O(N)
