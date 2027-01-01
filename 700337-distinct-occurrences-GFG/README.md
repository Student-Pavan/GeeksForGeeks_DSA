# [Distinct occurrences](https://www.geeksforgeeks.org/problems/distinct-occurrences/1)
## Hard
You are given two strings txt and pat, find the count of distinct occurrences of pat as a subsequence in txt.
Note: It is guaranteed that the ans will fit within a 32-bit integer.
Examples:
Input: txt = "abba", pat = "aba"
Output: 2
Explanation: There are 2 sub-sequences: [abba], [abba].
Input: txt = "banana", pat = "ban"
Output: 3
Explanation: There are 3 sub-sequences: [banana], [banana], [banana].

Constraints:1 ≤ txt.size(), pat.size() ≤ 10^3
txt consists only of lowercase English alphabets
pat consists only of lowercase English alphabets