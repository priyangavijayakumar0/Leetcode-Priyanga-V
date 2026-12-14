// Last updated: 12/14/2026, 11:11:46 AM
1class Solution {
2    public List<String> stringMatching(String[] words) {
3        List<String>result=new ArrayList<>();
4        
5        for(int i=0;i<words.length;i++){
6            for(int j=0;j<words.length;j++)
7            if(i != j && words[j].contains(words[i])){
8                result.add(words[i]);
9                break;
10            }
11
12        }
13        return result;
14        
15    }
16}