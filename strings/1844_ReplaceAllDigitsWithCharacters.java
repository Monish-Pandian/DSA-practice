/**
 * Problem: Replace All Digits with Characters (#1844)
 * Difficulty: Medium
 * Pattern: String
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/replace-all-digits-with-characters/
 */

class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(i%2==0){
              sb.append(s.charAt(i));
            }else{
                sb.append((char)(s.charAt(i-1)+(s.charAt(i)-'0')));
            }
        }
        return sb.toString();
    }
}
