/**
 * Problem: Subsequence After One Replacement (#3983)
 * Difficulty: Medium
 * Pattern: String
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/subsequence-after-one-replacement/
 */

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        int i = 0;
        int j = 0;

        while (i < n && j < m) {
            if (s.charAt(i) == t.charAt(j)) {
                i++;
            }
            j++;
        }

        int prefix = i;

        i = n - 1;
        j = m - 1;

        while (i >= 0 && j >= 0) {
            if (s.charAt(i) == t.charAt(j)) {
                i--;
            }
            j--;
        }

        int suffix = n - 1 - i;

        return prefix + suffix >= n - 1;
    }
}
