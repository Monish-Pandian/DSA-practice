/**
 * Problem: Minimum Average Difference (#2256)
 * Difficulty: Medium
 * Pattern: Array, Two Pointers
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/minimum-average-difference/
 */

class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total = 0;
        long prefix = 0;

        for (int num : nums) {
            total += num;
        }

        long min = Long.MAX_VALUE;
        int ans = 0;
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            prefix += nums[i];

            long left = prefix / (i + 1);
            long right = (i == n - 1) ? 0 :
                         (total - prefix) / (n - i - 1);

            long diff = Math.abs(left - right);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
