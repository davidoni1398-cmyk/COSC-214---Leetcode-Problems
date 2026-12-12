# Lab 3 — Linked Lists

**Name:** David Oni  
**Course:** COSC 214 — Data Structures and Algorithms

## 1. LeetCode 234 — Palindrome Linked List

The problem asks whether a singly linked list reads the same forward and backward.

### Solution
I use slow and fast pointers to find the end of the first half of the list. The slow pointer moves one node at a time, while the fast pointer moves two nodes at a time. I reverse the second half and compare its values with the values starting at the head. If any pair differs, the list is not a palindrome. Finally, I reverse the second half again to restore the original list.

For odd-length lists, the middle node does not need to be compared.

### Examples

| Input | Expected output |
|---|---|
| [1, 2, 2, 1] | true |
| [1, 2] | false |
| [1, 2, 1] | true |
| [7] | true |

### Complexity
- Time: O(n), where n is the number of nodes. Finding the midpoint, reversing, comparing, and restoring each take at most linear time.
- Auxiliary space: O(1), because the algorithm uses a fixed number of node references and no additional list or array.

Source: PalindromeLinkedList.java.

## 2. LeetCode 141 — Linked List Cycle

The problem asks whether repeatedly following next pointers can lead back to a previously reached node.

### Solution
I use Floyd's cycle detection algorithm. Both pointers begin at the head. The slow pointer moves one step, while the fast pointer moves two steps. If they meet at the same node after moving, a cycle exists. If the fast pointer or its next reference becomes null, the list ends and there is no cycle.

The pointers must be compared by reference rather than by value, since different nodes may contain identical values. The pos value in the examples describes where the tail connects; it is not an argument to the method.

### Examples

| Input | pos | Expected output |
|---|---:|---|
| [3, 2, 0, -4] | 1 | true |
| [1, 2] | 0 | true |
| [1] | -1 | false |
| [] | -1 | false |

### Complexity
- Time: O(n), where n is the number of distinct reachable nodes. The pointers either reach the end or meet within a linear number of steps.
- Auxiliary space: O(1), because only two pointers are needed. This also satisfies the follow-up question about constant memory.

Source: LinkedListCycle.java.

## Running the code

From the lab3 directory:

```bash
javac PalindromeLinkedList.java LinkedListCycle.java
java PalindromeLinkedList
java LinkedListCycle
```

The files include their own ListNode definitions and example main methods so they can run independently. For LeetCode, use its supplied ListNode type and place the solution methods in its Solution class.

Expected output for PalindromeLinkedList: true, false, true, true (one per line).
Expected output for LinkedListCycle: true, true, false, false (one per line).
