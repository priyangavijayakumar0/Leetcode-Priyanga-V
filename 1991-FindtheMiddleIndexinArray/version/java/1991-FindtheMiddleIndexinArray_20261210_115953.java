// Last updated: 12/10/2026, 11:59:53 AM
1class Solution {
2    public int findMiddleIndex(int[] nums) {
3        int left=0;
4        int right=0;
5        int total=0;
6        for(int i=0;i<nums.length;i++){
7             total+=nums[i];
8        }
9        for(int i=0;i<nums.length;i++){
10            right=total-left-nums[i];
11            if(left==right){
12                return i;
13            }
14            left+=nums[i];
15        }
16return -1;
17
18        
19    }
20}