// Last updated: 12/22/2026, 12:11:31 PM
1class Solution {
2    public int largestPerimeter(int[] nums) {
3        Arrays.sort(nums);
4        for(int i=nums.length-1;i>=2;i--){
5            int a=nums[i-2];
6            int b=nums[i-1];
7            int c=nums[i];
8            if(a+b>c){
9                return a+b+c;
10            }
11
12            
13        }
14        return 0;
15        
16    }
17}