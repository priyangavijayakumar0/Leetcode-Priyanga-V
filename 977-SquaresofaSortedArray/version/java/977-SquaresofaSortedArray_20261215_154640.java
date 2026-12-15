// Last updated: 12/15/2026, 3:46:40 PM
1class Solution {
2    public int[] sortedSquares(int[] nums) {
3        int [] r=new int  [nums.length];
4
5        for(int i=0;i<nums.length;i++){
6            r[i]=nums[i]*nums[i];
7        }
8        Arrays.sort(r);
9        return r;
10        
11    }
12}