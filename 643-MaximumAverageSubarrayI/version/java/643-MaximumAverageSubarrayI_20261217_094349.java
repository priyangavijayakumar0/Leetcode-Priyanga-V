// Last updated: 12/17/2026, 9:43:49 AM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        int sum=0;
4        
5        for(int i=0;i<k;i++){
6            sum+=nums[i]; 
7        }
8        int max=sum;
9        for(int i=k;i<nums.length;i++){
10            sum=sum+nums[i]-nums[i-k];
11            max=Math.max(max,sum);
12        }
13        return (double)max/k;
14        
15    }
16}