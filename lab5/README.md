# Lab 5 — Hash Maps

Name: David Oni  
Course: COSC 214 — Data Structures and Algorithms

## Tasks
1. BasicHashMapExample: insert, retrieve, update and remove student records.
2. FrequencyCount: count integer occurrences using getOrDefault.
3. FirstDuplicate: return the first repeated integer encountered, or null if none exists.
4. TwoSum: store previously visited values and indices; look up target minus the current number.
5. RomanToInteger: subtract a symbol when the following symbol has a greater value; otherwise add it.

## Complexity
| Task | Average time | Auxiliary space |
|---|---|---|
| Hash map insert, search, delete | O(1) per operation | O(1) per operation |
| Frequency count | O(n) | O(n) |
| First duplicate | O(n) | O(n) |
| Two Sum | O(n) | O(n) |
| Roman to Integer | O(n) | O(1) |

Two Sum visits each element once and performs average constant-time map operations. The map may hold up to n entries. Roman to Integer visits each character once and uses a fixed seven-entry map. Hash collisions can degrade the theoretical worst-case performance of hash table operations.

## Run
```bash
javac *.java
java BasicHashMapExample
java FrequencyCount
java FirstDuplicate
java TwoSum
java RomanToInteger
```

Expected output (not an execution log):
```
Alice
{101=Alice, 102=Robert}
{1=3, 2=2, 3=1, 4=1}
3
[0, 1]
1994
```

LeetCode: [Two Sum](https://leetcode.com/problems/two-sum/) and [Roman to Integer](https://leetcode.com/problems/roman-to-integer/). Use the corresponding method in LeetCode's Solution class. Actual screenshots or run logs should be added after execution.
