// Last updated: 12/18/2026, 11:45:42 AM
1class Solution {
2    public List<List<Integer>> permute(int[] nums) {
3        List<List<Integer>> res=new ArrayList<>();
4        res.add(new ArrayList<>());
5        for(int num:nums){
6            List<List<Integer>> temp=new ArrayList<>();
7            for(List<Integer> list:res){
8                for(int i=0;i<=list.size();i++){
9                List<Integer> arr=new ArrayList<>(list);
10                arr.add(i,num);
11                temp.add(arr);
12            }
13            }
14            res=temp;
15        }
16        return res;
17        
18    }
19}