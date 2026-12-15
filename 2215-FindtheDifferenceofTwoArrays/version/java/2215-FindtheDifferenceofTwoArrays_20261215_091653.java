// Last updated: 12/15/2026, 9:16:53 AM
1class Solution {
2    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
3        List<Integer>r1=new ArrayList<>();
4        List<Integer>r2=new ArrayList<>();
5        for(int i=0;i<nums1.length;i++){
6            boolean found=false;
7            for(int j=0;j<nums2.length;j++){
8                if(nums1[i]==nums2[j]){
9                    found=true;
10                    break;
11                }
12            }
13                if(!found&&!r1.contains(nums1[i])){
14                  r1.add(nums1[i]);
15                }
16        }  
17        for(int i=0;i<nums2.length;i++){
18            boolean found=false;
19            for(int j=0;j<nums1.length;j++){
20                if(nums2[i]==nums1[j]){
21                    found=true;
22                    break;
23                }
24            }
25                if(!found&&!r2.contains(nums2[i])){
26                  r2.add(nums2[i]);
27                }
28        }
29        return Arrays.asList(r1,r2);  
30    }
31}