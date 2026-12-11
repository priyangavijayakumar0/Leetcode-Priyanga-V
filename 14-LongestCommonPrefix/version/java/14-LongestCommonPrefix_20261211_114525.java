// Last updated: 12/11/2026, 11:45:25 AM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3            char[] a=strs[0].toCharArray();
4            String r="";
5            for(int i=0;i<a.length;i++){
6                char ch=a[i];
7                for(int j=1;j<strs.length;j++){
8                    if(i>=strs[j].length()||strs[j].charAt(i)!=ch){
9                        return r;
10                    }
11                
12                }
13                r+=ch;
14            }
15
16     return r;
17
18        
19    }
20}