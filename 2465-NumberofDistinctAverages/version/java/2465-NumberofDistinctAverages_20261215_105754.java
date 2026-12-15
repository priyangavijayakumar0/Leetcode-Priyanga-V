// Last updated: 12/15/2026, 10:57:54 AM
1class Solution {
2    public int distinctAverages(int[] nums) {
3        Arrays.sort(nums);
4        HashSet <Double> set=new HashSet<>();
5        int i=0;
6        int j=nums.length-1;
7        while(i<j){
8            int sum=nums[i]+nums[j];
9            double avg=sum/2.0;
10            set.add(avg);
11            i++;
12            j--;
13
14        }
15        return set.size();
16        
17    }
18}