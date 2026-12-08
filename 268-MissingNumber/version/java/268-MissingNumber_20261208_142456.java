// Last updated: 12/8/2026, 2:24:56 PM
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int total=n*(n+1)/2;
5        int sum=0;
6        for(int i=0;i<nums.length;i++){
7           sum=sum+nums[i];
8        }
9        return total-sum;
10        
11    }
12}