// Last updated: 12/7/2026, 2:23:51 PM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        for(int i=0;i<nums.length;i++){
4        for(int j=i+1;j<nums.length;j++){
5            int result=nums[i]+nums[j];
6            if(result == target){
7                return new int[]{i,j};
8            }
9        }
10        }
11        return new int[]{};
12        
13    }
14}