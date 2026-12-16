// Last updated: 12/16/2026, 3:24:28 PM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet <Integer> r=new HashSet <>();
4        for(int i=0;i<nums1.length;i++){
5            for(int j=0;j<nums2.length;j++){
6                if(nums1[i]==nums2[j]){
7                    r.add(nums1[i]);
8                    break;
9                }
10            }
11        }
12        int [] result=new int[r.size()];
13        int k=0;
14        for(int num:r){
15            result[k]=num;
16            k++;
17        }
18        return result;
19        
20    }
21}