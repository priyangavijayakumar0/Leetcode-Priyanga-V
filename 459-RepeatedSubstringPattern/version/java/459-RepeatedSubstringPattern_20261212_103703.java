// Last updated: 12/12/2026, 10:37:03 AM
1class Solution {
2    public boolean repeatedSubstringPattern(String s) {
3        String t =s+s;
4        return t.substring(1,t.length()-1) .contains(s);
5        
6    }
7}