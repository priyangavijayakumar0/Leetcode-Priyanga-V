// Last updated: 12/24/2026, 3:10:52 PM
1class Solution {
2    public int[] sortByBits(int[] arr) {
3        for(int i=0;i<arr.length;i++){
4            for(int j=i+1;j<arr.length;j++){
5                int c1=Integer.bitCount(arr[i]);
6                int c2=Integer.bitCount(arr[j]);
7                if(c1>c2){
8                    int temp=arr[i];
9                    arr[i]=arr[j];
10                    arr[j]=temp;
11                }
12                else if(c1==c2&&arr[i]>arr[j]){
13                    int temp=arr[i];
14                    arr[i]=arr[j];
15                    arr[j]=temp;
16                }
17            }
18        }
19        return arr;
20        
21    }
22}