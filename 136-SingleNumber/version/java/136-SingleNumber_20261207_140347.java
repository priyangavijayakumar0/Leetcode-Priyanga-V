// Last updated: 12/7/2026, 2:03:47 PM
1class Solution {
2    public int singleNumber(int[] nums) {
3       int   result=0;
4        for(int i=0;i<nums.length;i++){
5            result=result^nums[i];
6
7        }
8        return result;
9
10        
11    }
12}