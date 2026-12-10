/**
 * Problem: Replace Elements in an Array (#2295)
 * Difficulty: Medium
 * Pattern: Array, Hash Map
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 * LeetCode: https://leetcode.com/problems/replace-elements-in-an-array/
 */

import java.util.*;
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }
        for(int[] arr:operations){
            int i=map.get(arr[0]);
            nums[i]=arr[1];
            map.put(arr[1],i);
        }
        return nums;
    }
}
