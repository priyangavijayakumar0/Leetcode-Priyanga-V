// Last updated: 12/21/2026, 9:50:00 PM
1class Solution {
2    public List<List<Integer>> subsets(int[] nums) {
3        List<List<Integer>> res=new ArrayList<>();
4        res.add(new ArrayList<>());
5        for(int num:nums){
6            int n= res.size();
7            for(int i=0;i<n;i++){
8                List<Integer> temp=new ArrayList<>(res.get(i));
9                temp.add(num);
10                res.add(temp);
11            }
12        }
13            return res;
14             
15        }
16    
17}