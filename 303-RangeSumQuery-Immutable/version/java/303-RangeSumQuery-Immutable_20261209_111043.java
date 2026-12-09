// Last updated: 12/9/2026, 11:10:43 AM
1class NumArray {
2    int[]arr;
3
4    public NumArray(int[] nums) {
5        arr=nums;
6        
7    }
8    
9    public int sumRange(int left, int right) {
10        int sum =0;
11        for(int i=left;i<=right;i++){
12           sum+=arr[i];
13        }
14        return sum;
15        
16    }
17}
18
19/**
20 * Your NumArray object will be instantiated and called as such:
21 * NumArray obj = new NumArray(nums);
22 * int param_1 = obj.sumRange(left,right);
23 */