// Last updated: 12/22/2026, 2:16:05 PM
1class Solution {
2    public int heightChecker(int[] heights) {
3        int [] h=heights.clone();
4        Arrays.sort(heights);
5        int c=0;
6        for(int i=0;i<heights.length;i++){
7            if(h[i]!=heights[i]){
8                c++;
9            }
10        }
11        return c;
12        
13        
14    }
15}