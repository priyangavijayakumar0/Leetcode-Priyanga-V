// Last updated: 12/24/2026, 10:10:40 AM
1// class Solution {
2//     public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3//         int n= nums1.length;
4//         int m=nums2.length;
5//         int [] res=new int [n+m];
6//         int k=0;
7//         for(int i=0;i<nums1.length;i++){
8//             res[k]=nums1[i];
9//             k++;
10//         }
11//         for(int i=0;i<nums2.length;i++){
12//             res[k]=nums2[i];
13//             // k++;
14//         }
15//         Arrays.sort(res);
16//         double median;
17//         if(res.length%2!=0){
18//             median=res[res.length/2];
19//         }
20//         else{
21//             median=(res[res.length/2]+res[res.length/2-1])/2.0;
22//         }
23        
24// return median;
25        
26//     }
27// }
28class Solution {
29    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
30
31        if(nums1.length > nums2.length) {
32            return findMedianSortedArrays(nums2, nums1);
33        }
34
35        int n = nums1.length;
36        int m = nums2.length;
37
38        int low = 0;
39        int high = n;
40
41        while(low <= high) {
42
43            int cut1 = (low + high) / 2;
44            int cut2 = (n + m + 1) / 2 - cut1;
45
46            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
47            int right1 = (cut1 == n) ? Integer.MAX_VALUE : nums1[cut1];
48
49            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
50            int right2 = (cut2 == m) ? Integer.MAX_VALUE : nums2[cut2];
51
52            if(left1 <= right2 && left2 <= right1) {
53
54                if((n + m) % 2 == 0) {
55                    return (Math.max(left1, left2) +
56                            Math.min(right1, right2)) / 2.0;
57                }
58                else {
59                    return Math.max(left1, left2);
60                }
61            }
62
63            else if(left1 > right2) {
64                high = cut1 - 1;
65            }
66
67            else {
68                low = cut1 + 1;
69            }
70        }
71
72        return 0.0;
73    }
74}