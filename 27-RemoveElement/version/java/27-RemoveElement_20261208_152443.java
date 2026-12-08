// Last updated: 12/8/2026, 3:24:43 PM
1class Solution {
2    public int removeElement(int[] nums, int val) {
3        int j=0;
4        for(int i=0;i<nums.length;i++){
5          if(nums[i]!=val){
6            nums[j]=nums[i];
7            j++;
8          }
9        }
10        return j;
11    }
12}