// Last updated: 12/14/2026, 2:47:47 PM
1class Solution {
2    public int sumOfUnique(int[] nums) {
3        
4        int freq[]=new int[256];
5        for(int i=0;i<nums.length;i++){
6            freq[nums[i]]++;
7        }
8        int sum=0;
9        for(int i=0;i<nums.length;i++){
10            if(freq[nums[i]]==1){
11                sum+=nums[i];
12
13            }
14        }
15        return sum;
16    }
17}