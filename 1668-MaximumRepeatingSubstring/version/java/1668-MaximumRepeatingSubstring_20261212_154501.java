// Last updated: 12/12/2026, 3:45:01 PM
1class Solution {
2    public int maxRepeating(String sequence, String word) {
3        String str=word;
4        int c=0;
5        while(sequence.contains(str)){
6            c++;
7            str+=word;
8        }
9        return c;
10        
11    }
12}