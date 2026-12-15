// Last updated: 12/15/2026, 11:41:00 AM
1class Solution {
2    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
3        
4        int c1=0;
5        int c2=0;
6        for(int i=0;i<nums1.length;i++){
7            for(int j=0;j<nums2.length;j++){
8                 if(nums1[i]==nums2[j]){
9                    c1++;
10                    break;
11                 }
12            }
13        }
14        for(int i=0;i<nums2.length;i++){
15            for(int j=0;j<nums1.length;j++){
16                 if(nums2[i]==nums1[j]){
17                    c2++;
18                    break;
19                 }
20            }
21        }
22        return new int[]{c1,c2};
23
24    }
25}