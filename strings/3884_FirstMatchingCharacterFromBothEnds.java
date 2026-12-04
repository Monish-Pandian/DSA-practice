/**
 * Problem: First Matching Character From Both Ends (#3884)
 * Difficulty: Medium
 * Pattern: String
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/first-matching-character-from-both-ends/
 */

class Solution {
    public int firstMatchingIndex(String s) {
       int n=s.length();
       for(int i=0;i<n;i++){
        char c1=s.charAt(i);
        char c2=s.charAt(n-i-1);
        if(c1==c2){
            return i;
        }
       } 
       return -1;
    }
}
