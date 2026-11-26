/**
 * Problem: Stone Removal Game (#3360)
 * Difficulty: Medium
 * Pattern: Array
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 * LeetCode: https://leetcode.com/problems/stone-removal-game/
 */

class Solution {
    public boolean canAliceWin(int n) {
        if(n<10)return false;
        n=-10;
        boolean win=true;
        while(n>0){
            n--;
            win=!win;
        }
        return win;
    }
}
