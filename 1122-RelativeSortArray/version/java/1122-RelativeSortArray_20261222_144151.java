// Last updated: 12/22/2026, 2:41:51 PM
1class Solution {
2    public int[] relativeSortArray(int[] arr1, int[] arr2) {
3        int []a=new int[arr1.length];
4        int k=0;
5        for(int i=0;i<arr2.length;i++){
6            for(int j=0;j<arr1.length;j++){
7                if(arr2[i]==arr1[j]){
8                    a[k]=arr1[j];
9                    k++;
10                    arr1[j]=-1;
11                }
12            }
13        }
14        Arrays.sort(arr1);
15        for(int i=0;i<arr1.length;i++){
16            if(arr1[i]!=-1){
17                a[k]=arr1[i];
18                k++;
19            }
20        }
21        return a;
22        
23    }
24}