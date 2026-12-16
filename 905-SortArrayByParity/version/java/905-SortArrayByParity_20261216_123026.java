// Last updated: 12/16/2026, 12:30:26 PM
1class Solution {
2    public int[] sortArrayByParity(int[] nums) {
3        int [] r=new int[nums.length];
4        int ind=0;
5        for(int i=0;i<nums.length;i++){
6               if(nums[i]%2==0){
7                r[ind]=nums[i];
8                ind++;
9               }
10        }
11        for(int i=0;i<nums.length;i++){
12            if(nums[i]%2!=0){
13                r[ind]=nums[i];
14                ind++;
15            }
16        }
17        return r;
18        
19    }
20}