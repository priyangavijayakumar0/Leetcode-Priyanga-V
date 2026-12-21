// Last updated: 12/21/2026, 10:16:31 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int sum=0;
4        int max=nums[0];
5        for(int i=0;i<nums.length;i++){
6            sum=sum+nums[i];
7            if(max<sum){
8                max=sum;
9            }
10            if(sum<0){
11                sum=0;
12            }
13
14        }
15        return max;
16        
17    }
18}