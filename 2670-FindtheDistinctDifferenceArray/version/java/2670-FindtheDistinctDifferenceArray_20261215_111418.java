// Last updated: 12/15/2026, 11:14:18 AM
1class Solution {
2    public int[] distinctDifferenceArray(int[] nums) {
3        int [] result=new int [nums.length];
4        for(int i=0;i<nums.length;i++){
5            HashSet<Integer> set1=new HashSet<>();
6            HashSet<Integer> set2=new HashSet<>();
7            for(int j=0;j<=i;j++){
8                set1.add(nums[j]);
9            }
10            for(int j=i+1;j<nums.length;j++){
11                set2.add(nums[j]);
12            }
13            result[i]=set1.size()-set2.size();
14
15        }
16        return result;
17        
18    }
19}