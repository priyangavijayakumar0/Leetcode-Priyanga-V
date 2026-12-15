// Last updated: 12/15/2026, 9:42:34 AM
1class Solution {
2    public char repeatedCharacter(String s) {
3        int [] freq=new int[256];
4        for(int i=0;i<s.length();i++){
5            char ch=s.charAt(i);
6            freq[ch]++;
7      
8            if(freq[ch]==2){
9                return ch;
10                
11            }
12        }
13        return ' ';
14        
15    }
16}