// Last updated: 12/8/2026, 2:55:54 PM
1class Solution {
2    public void merge(int[] nums1, int m, int[] nums2, int n) {
3        List<Integer>r1=new ArrayList<>();
4        for(int i=0;i<m;i++){
5            r1.add(nums1[i]);
6        }
7        List<Integer>r2=new ArrayList<>();
8        for(int i=0;i<n;i++){
9            r2.add(nums2[i]);
10        }
11        r1.addAll(r2);
12        Collections.sort(r1);
13        for(int i=0;i<r1.size();i++){
14            nums1[i]=r1.get(i);
15        }
16        
17    }
18}