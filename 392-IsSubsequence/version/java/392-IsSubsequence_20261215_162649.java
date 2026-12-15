// Last updated: 12/15/2026, 4:26:49 PM
1class Solution {
2    public boolean isSubsequence(String s, String t) {
3        int i=0;
4        for(int j=0;j<t.length();j++){
5            if(i<s.length() && s.charAt(i)== t.charAt(j)){
6                i++;
7            }
8        }
9return i==s.length();
10        
11    }
12}