# Remove duplicates from Sorted array

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Easy | **Difficulty:** Easy

## Approach
Use two pointers; one (i) tracks the position of the last unique element found, and another (j) scans through the array. Whenever arr[j] differs from arr[i], increment i and copy arr[j] to arr[i]. This works because the array is sorted, so duplicates are adjacent. Finally return i+1 as the count of unique elements, with the unique elements placed at the front of the array.

## Complexity
- Time: O(N)
- Space: O(1)
