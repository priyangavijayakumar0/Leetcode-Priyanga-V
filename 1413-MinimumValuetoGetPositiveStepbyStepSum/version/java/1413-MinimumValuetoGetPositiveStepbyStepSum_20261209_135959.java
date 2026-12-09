// Last updated: 12/9/2026, 1:59:59 PM
1class Solution {
2    public int minStartValue(int[] nums) {
3        int [] r=new int[nums.length];
4        int sum=0;
5       int min=0;
6      for(int i=0;i<nums.length;i++){
7        sum+=nums[i];
8        if(sum<min){
9            min=sum;
10        }
11 
12      }
13      return 1-min;
14        
15    }
16}