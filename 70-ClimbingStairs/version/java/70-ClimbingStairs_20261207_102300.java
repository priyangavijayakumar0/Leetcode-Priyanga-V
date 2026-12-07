// Last updated: 12/7/2026, 10:23:00 AM
1class Solution {
2    public int climbStairs(int n) {
3        int a=1;
4        int b=2;
5        if(n==0||n==1){
6            return n;
7        }
8        for(int i=2;i<n;i++){
9            int c=a+b;
10            a=b;
11            b=c;
12        }
13        return b;
14    }
15}