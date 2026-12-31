# [Interleaved Strings](https://www.geeksforgeeks.org/problems/interleaved-strings/1)
## Medium
Given strings s1, s2, and s3, find whether s3 is formed by an interleaving of s1 and s2.
Interleaving of two strings s1 and s2 is a way to mix their characters to form a new string s3, while maintaining the relative order of characters from s1 and s2. Conditions for interleaving:
Characters from s1 must appear in the same order in s3 as they are in s1.Characters from s2 must appear in the same order in s3 as they are in s2.The length of s3 must be equal to the combined length of s1 and s2.Examples :Input: s1 = "AAB", s2 = "AAC", s3 = "AAAABC"
Output: true
Explanation: s3 can be formed by interleaving "AAB" and "AAC" while keeping the order of characters in both.Input: s1 = "ab", s2 = "c", s3 = "acb"
Output: true
Explanation: Placing "c" between 'a' and 'b' gives "acb", which keeps the order of characters in s1 and s2.Input: s1 = "YX", s2 = "X", s3 = "XXY"
Output: false
Explanation: "XXY" is not an interleaving of "YX" and "X". The only strings that can be formed are "XYX" and "YXX".

Constraints:1 ≤ s1.size(), s2.size() ≤ 300
1 ≤ s3.size() ≤ 600
s1 consists only of English alphabets
s2 consists only of English alphabets
s3 consists only of English alphabets