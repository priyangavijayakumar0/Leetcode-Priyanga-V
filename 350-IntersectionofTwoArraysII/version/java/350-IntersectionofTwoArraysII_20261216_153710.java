// Last updated: 12/16/2026, 3:37:10 PM
1class Solution {
2    public int[] intersect(int[] nums1, int[] nums2) {
3        List <Integer> r=new ArrayList <>();
4        boolean [] used=new boolean [nums2.length];
5        for(int i=0;i<nums1.length;i++){
6            for(int j=0;j<nums2.length;j++){
7                if(nums1[i]==nums2[j] && !used[j]){
8                    r.add(nums1[i]);
9                    used[j]=true;
10                    break;
11                    
12                }
13            }
14        }
15        int [] result=new int[r.size()];
16        int k=0;
17        for(int num:r){
18            result[k]=num;
19            k++;
20        }
21        return result;
22        
23    }
24}