// Last updated: 12/18/2026, 12:23:40 PM
1class Solution {
2    public int minimumRecolors(String blocks, int k) {
3        int min=Integer.MAX_VALUE;
4       
5        for(int i=0;i<=blocks.length()-k;i++){
6            int c=0;
7            for(int j=i;j<i+k;j++){
8            char ch= blocks.charAt(j);
9            if(ch=='W'){
10                c++;
11            }
12            }
13            if(c<min){
14                min=c;
15            }
16        }
17        return min;
18        
19    }
20}