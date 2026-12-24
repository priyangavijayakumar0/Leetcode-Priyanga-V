// Last updated: 12/24/2026, 2:21:35 PM
1class Solution {
2    public int[] arrayRankTransform(int[] arr) {
3       int [] a=arr.clone();
4       Arrays.sort(a);
5       int rank=1;
6       HashMap<Integer,Integer> map=new HashMap<>();
7       for(int i=0;i<a.length;i++){
8        if(!map.containsKey(a[i])){
9            map.put(a[i],rank);
10            rank++;
11        }
12
13       }
14       for(int i=0;i<arr.length;i++){
15        arr[i]=map.get(arr[i]);
16       }
17       return arr;
18    }
19}