// Last updated: 12/9/2026, 11:41:09 AM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int left=0;
4        int total=0;
5        for(int i=0;i<nums.length;i++){
6            total+=nums[i];
7        }
8        for(int i=0;i<nums.length;i++){
9            int right=total-left-nums[i];
10           
11            if(left==right){
12                return i;
13                
14            }
15             left+=nums[i];
16        }
17        return -1;
18        
19    }
20}