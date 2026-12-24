// Last updated: 12/24/2026, 9:03:27 AM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        Set<Integer>r=new TreeSet<>();
4        for(int i=0;i<nums.length;i++){
5            r.add(nums[i]);
6        }
7        int i=0;
8        for(int num :r){
9             nums[i]=num;
10             i++;
11        }
12        return i;
13    }
14}