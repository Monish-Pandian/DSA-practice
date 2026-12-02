/**
 * Problem: Smallest String With Swaps (#1202)
 * Difficulty: Medium
 * Pattern: String, Hash Map
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 * LeetCode: https://leetcode.com/problems/smallest-string-with-swaps/
 */

import java.util.*;
class Solution {

    int find(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = find(parent, parent[x]);
        }
        return parent[x];
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();
        int[] parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (List<Integer> pair : pairs) {
            int a = pair.get(0);
            int b = pair.get(1);

            int rootA = find(parent, a);
            int rootB = find(parent, b);

            if (rootA != rootB) {
                parent[rootB] = rootA;
            }
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            map.putIfAbsent(root, new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(parent, i);

            result.append(map.get(root).poll());
        }

        return result.toString();
    }
}
