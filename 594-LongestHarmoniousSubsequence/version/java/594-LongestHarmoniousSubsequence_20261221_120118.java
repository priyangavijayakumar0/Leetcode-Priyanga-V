// Last updated: 12/21/2026, 12:01:18 PM
1class Solution {
2    public int findLHS(int[] nums) {
3        Arrays.sort(nums);
4        int c=0;
5        for(int i=0;i<nums.length;i++){
6            for(int j=i+1;j<nums.length;j++){
7                if(nums[j]-nums[i]==1){
8                    c=Math.max(c,j-i+1);
9                }
10            }
11            
12        }
13        return c;
14        
15        
16    }
17}