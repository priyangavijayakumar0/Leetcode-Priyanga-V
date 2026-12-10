// Last updated: 12/10/2026, 11:38:29 AM
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        
4        int n=arr.length;
5        int result=0;
6        for(int i=0;i<n;i++){
7            for(int j=1;j<=n-i;j++){
8                if(j%2!=0){
9                    int sum=0;
10                    for(int k=i;k<i+j;k++){
11                           sum+=arr[k];    
12                    } 
13                    result+=sum;
14                }
15            }
16        }
17            return result;
18        }
19      
20}