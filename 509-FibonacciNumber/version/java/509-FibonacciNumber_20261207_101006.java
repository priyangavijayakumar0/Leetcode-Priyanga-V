// Last updated: 12/7/2026, 10:10:06 AM
1class Solution {
2    public int fib(int n) {
3        int a=0;
4        int b=1;
5        if(n<=1){
6            return n;    
7        }
8        for(int i=2;i<=n;i++){
9           int c=a+b;
10           a=b;
11           b=c;
12
13        }
14        return b;
15        
16    }
17}