/**
 * Problem: Check if All A's Appears Before All B's (#2124)
 * Difficulty: Medium
 * Pattern: String
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/
 */

class Solution {
    public boolean checkString(String s) {
        for(int i=0;i<s.length()-1;i++){
            int check=s.charAt(i+1)-s.charAt(i);
            if(check<0){
              return false;
            }
        }
        return true;
    }
}
