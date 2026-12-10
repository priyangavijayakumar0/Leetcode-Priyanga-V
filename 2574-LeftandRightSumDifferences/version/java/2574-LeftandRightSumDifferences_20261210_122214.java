// Last updated: 12/10/2026, 12:22:14 PM
1class Solution {
2    public int[] leftRightDifference(int[] nums) {
3        int [] r=new int [nums.length];
4        for(int i=0;i<nums.length;i++){
5            int left=0;
6            int right=0;
7             for(int j=0;j<i;j++){
8                   left+=nums[j];
9             }
10             for(int j=i+1;j<nums.length;j++){
11                right+=nums[j];
12             }
13             int diff=0;
14             diff=left-right;
15             r[i]=Math.abs(diff);
16        }
17        return r;
18        
19    }
20}