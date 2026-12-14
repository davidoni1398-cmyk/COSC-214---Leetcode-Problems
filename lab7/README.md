# Lab 7 — Priority Queues and Binary Heaps
Name: David Oni
Course: COSC 214

## Warm-up
A priority queue models the hospital emergency room because patients are served by priority instead of arrival order.

## Exercise 1
Array: [2,6,9,12,15]
```
       2
      / \
     6   9
    / \
   12 15
```
Root: 2. Leaves: 9, 12, 15. Parent of 12: 6.

## Guided construction
Insert 5: [5]
Insert 1: [5,1] -> [1,5]
Insert 8: [1,5,8]
Insert 3: [1,5,8,3] -> [1,3,8,5]
3 moves up because its parent 5 is greater than it. This violates the min-heap parent <= child rule. Heapify-up fixes the violation.

## Exercise 2
Insert 10,4,15,2. Roots: 10,4,4,2.
Typical Java heap arrays: [10], [4,10], [4,10,15], [2,4,15,10].
The heap is not fully sorted; only the parent-child ordering is guaranteed.

## Problems and complexity
| Problem | Approach | Time | Auxiliary space (excluding returned list) |
|---|---|---|---|
| Sorted output | Min heap, poll all | O(n log n) | O(n) |
| Find maximum | Max heap, peek | O(n log n) | O(n) |
| K smallest | Min heap, poll k | O(n log n) | O(n) |
| K largest | Min heap capped at k | O(n log(k+1)) | O(k) |
| Kth largest stream | Min heap capped at k | O(n log(k+1)) initialization, O(log(k+1)) per add | O(k) |
| Last stone weight | Max heap, poll two and reinsert difference | O(n log n) | O(n) |

Heap insertion and removal take O(log n), peek takes O(1), and bottom-up heap construction takes O(n). The code uses repeated insertion rather than bottom-up construction.

## Conceptual checkpoint
1. A heap avoids sorting the entire collection repeatedly; insertion and removal take logarithmic time.
2. Use a min heap to access the smallest item and a max heap to access the largest. A bounded min heap also tracks the k largest values.
3. When k is much smaller than n, O(n log k) reduces work and a bounded heap reduces storage.

## Run
```bash
javac *.java
java HeapExercises
java KthLargest
java LastStoneWeight
```
Expected results (not execution logs):
HeapExercises roots: 10,4,4,2; sorted output [1,2,4,7]; maximum 7; two smallest [1,2]; two largest [7,4].
KthLargest: 4,5,5,8,8.
LastStoneWeight: 1.

LeetCode: [703](https://leetcode.com/problems/kth-largest-element-in-a-stream/) and [1046](https://leetcode.com/problems/last-stone-weight/). Add actual execution evidence after running.
