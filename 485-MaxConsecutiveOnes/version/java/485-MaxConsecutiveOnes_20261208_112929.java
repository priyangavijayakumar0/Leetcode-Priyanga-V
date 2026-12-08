// Last updated: 12/8/2026, 11:29:29 AM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int c=0;
4        int max=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==1){
7                c++;
8            }
9            else{
10                c=0;
11            }
12            if(max<c){
13                max=c;
14            }
15        }
16        return max;
17    }
18}