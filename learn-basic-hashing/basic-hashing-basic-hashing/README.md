# Basic Hashing

**Source:** https://takeuforward.org/dsa/strivers-a2z-sheet-learn-dsa-a-to-z | **Topic:** Learn Basic Hashing | **Difficulty:** Easy

## Approach
Use an array (or hash map) as a direct-address hash table to store frequency counts of elements. First, find the maximum element in the input array to size the hash array appropriately. Then iterate through the array once, incrementing the count at the index corresponding to each element's value. For querying the frequency of any number, simply return the value stored at that index in the hash array. This is the classic 'basic hashing' technique used for counting occurrences and answering frequency queries in O(1) time after an O(N) preprocessing step.

## Complexity
- Time: O(N + Q) where N is the size of the input array and Q is the number of queries (O(N) for building the hash table and O(1) per query)
- Space: O(M) where M is the range of input values (maximum element + 1) used for the hash array
