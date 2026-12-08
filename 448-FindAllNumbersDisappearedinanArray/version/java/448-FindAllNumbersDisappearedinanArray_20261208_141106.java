// Last updated: 12/8/2026, 2:11:06 PM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3        List<Integer> result=new ArrayList<>();
4        int [] arr=new int[nums.length+1];
5        for(int i=0;i<nums.length;i++){
6            arr [nums[i]] = 1;
7        }
8            for(int i=1;i<=nums.length;i++){
9                if(arr[i]==0){
10                result.add(i);
11            }
12        }
13     return result;
14        
15    }
16}