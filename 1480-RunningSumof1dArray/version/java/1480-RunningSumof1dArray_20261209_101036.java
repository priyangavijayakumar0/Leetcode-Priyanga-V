// Last updated: 12/9/2026, 10:10:36 AM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int[]r=new int[nums.length];
4        for(int i=0;i<nums.length;i++){
5            int sum=0;
6            for(int j=0;j<=i;j++){
7                
8                  sum=sum+nums[j];
9            }
10            r[i]=sum;
11
12        }
13        return r;
14        
15        
16    }
17}