// Last updated: 12/24/2026, 2:04:29 PM
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        if(nums1.length>nums2.length){
4            return findMedianSortedArrays(nums2,nums1);
5        }
6        int n=nums1.length;
7        int m=nums2.length;
8        
9        int low=0;
10        int high=n;
11         
12        while(low<=high){
13            int cut1=(low+high)/2;
14            int cut2=(n+m+1)/2 -cut1;
15
16            int left1=(cut1==0)?Integer.MIN_VALUE:nums1[cut1-1];
17            int right1=(cut1==n)?Integer.MAX_VALUE:nums1[cut1];
18
19            int left2=(cut2==0)?Integer.MIN_VALUE:nums2[cut2-1];
20            int right2=(cut2==m)?Integer.MAX_VALUE:nums2[cut2];
21
22            if (left1<=right2 && left2<=right1){
23                if((n+m)%2==0){
24                    return (Math.max(left1,left2)+Math.min(right1,right2))/2.0;
25                }
26                else{
27                    return Math.max(left1,left2);
28                }
29
30            }
31            else if(left1>right2){
32                high=cut1-1;
33            }
34            else{
35                low=cut1+1;
36            }
37
38
39        }
40        return 0.0;
41        
42    }
43}