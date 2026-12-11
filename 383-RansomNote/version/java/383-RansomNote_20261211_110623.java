// Last updated: 12/11/2026, 11:06:23 AM
1class Solution {
2    public boolean canConstruct(String r, String m) {
3        int [] freq=new int [256];
4        for(int i=0;i<m.length();i++){
5            char ch=m.charAt(i);
6            freq[ch]++;
7        }
8        for(int i=0;i<r.length();i++){
9            char ch=r.charAt(i);
10            freq[ch]--;
11            if(freq[ch]<0){
12              return false;
13            }
14        }
15        return true;
16        
17    }
18}