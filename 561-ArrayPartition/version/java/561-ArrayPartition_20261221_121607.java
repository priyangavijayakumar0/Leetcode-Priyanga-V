// Last updated: 12/21/2026, 12:16:07 PM
1class Solution {
2    public int arrayPairSum(int[] nums) {
3        
4        Arrays.sort(nums);
5        int sum=0;
6        for(int i=0;i<nums.length;i+=2){
7            sum+=nums[i];
8        }
9        return sum;
10    }
11}