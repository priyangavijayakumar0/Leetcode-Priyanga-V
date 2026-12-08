// Last updated: 12/8/2026, 12:04:26 PM
1class Solution {
2    public int thirdMax(int[] nums) {
3        long first=Long.MIN_VALUE;
4        long second=Long.MIN_VALUE;
5        long third=Long.MIN_VALUE;
6        for(int i=0;i<nums.length;i++){
7            if(nums[i]==first||nums[i]==second||nums[i]==third){
8                continue;
9            }
10            if(nums[i]>first){
11                third=second;
12                second=first;
13                first=nums[i];
14            }
15            else if(nums[i]>second){
16                third=second;
17                second=nums[i];
18            }
19            else if(nums[i]>third){
20                third=nums[i];
21            }
22            
23        }
24        if(third==Long.MIN_VALUE){
25            return (int) first;
26        }
27        return (int)third;
28        
29    }
30}