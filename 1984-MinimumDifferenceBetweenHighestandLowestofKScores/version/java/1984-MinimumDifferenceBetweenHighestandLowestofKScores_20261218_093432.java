// Last updated: 12/18/2026, 9:34:32 AM
1class Solution {
2    public int minimumDifference(int[] nums, int k) {
3        Arrays.sort(nums);
4        int min=Integer.MAX_VALUE;
5        for(int i=0;i<=nums.length-k;i++){
6            int diff=nums[i+k-1]-nums[i];
7            if(diff<min){
8                min=diff;
9            }
10
11        }
12        return min;
13        
14    }
15}