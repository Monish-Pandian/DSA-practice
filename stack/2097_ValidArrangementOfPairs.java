/**
 * Problem: Valid Arrangement of Pairs (#2097)
 * Difficulty: Medium
 * Pattern: Stack
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 * LeetCode: https://leetcode.com/problems/valid-arrangement-of-pairs/
 */

import java.util.*;
class Solution {

    Map<Integer, Stack<Integer>> graph = new HashMap<>();
    List<int[]> result = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> degree = new HashMap<>();

        for (int[] p : pairs) {
            int u = p[0], v = p[1];

            graph.computeIfAbsent(u, k -> new Stack<>()).push(v);

            degree.put(u, degree.getOrDefault(u, 0) + 1);
            degree.put(v, degree.getOrDefault(v, 0) - 1);
        }

        int start = pairs[0][0];

        for (int node : degree.keySet()) {
            if (degree.get(node) == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(result);

        return result.toArray(new int[0][]);
    }

    void dfs(int node) {

        Stack<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {
            int next = edges.pop();

            dfs(next);

            result.add(new int[]{node, next});
        }
    }
}
