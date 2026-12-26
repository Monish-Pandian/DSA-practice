/**
 * Problem: Toggle Light Bulbs (#3842)
 * Difficulty: Medium
 * Pattern: Array
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/toggle-light-bulbs/
 */

import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr =new boolean[101];
        for(int i:bulbs){
            arr[i]=!arr[i];
        }
        List<Integer> l=new ArrayList<>();
        for(int i=1;i<101;i++){
            if(arr[i])l.add(i);
        }
        return l;
    }
}
