// Last updated: 12/14/2026, 11:26:28 AM
1class Solution {
2    public int isPrefixOfWord(String sentence, String searchWord) {
3        String [] words= sentence.split(" ");
4        for(int i=0;i<words.length;i++){
5            if(words[i].startsWith(searchWord)){
6                return i+1;
7            }
8        }
9        return -1;
10        
11    }
12}