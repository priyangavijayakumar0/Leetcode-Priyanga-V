// Last updated: 12/15/2026, 12:36:25 PM
1class Solution {
2    public int maxFrequencyElements(int[] nums) {
3        int [] freq=new int [256];
4        for(int i=0;i<nums.length;i++){
5            freq[nums[i]]++;
6        }
7        int max=0;
8        int c=0;
9        for(int i=0;i<nums.length;i++){
10            if(freq[nums[i]]>max){
11                max=freq[nums[i]];
12            }
13        }
14        for(int i=0;i<256;i++){
15          if(freq[i]==max){
16            c+=freq[i];
17          }
18        }
19        return c;
20        
21    }
22}