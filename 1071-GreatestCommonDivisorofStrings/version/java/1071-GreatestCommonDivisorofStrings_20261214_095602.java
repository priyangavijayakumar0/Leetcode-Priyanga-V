// Last updated: 12/14/2026, 9:56:02 AM
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if(!(str1+str2).equals(str2+str1)){
4            return "";
5        }
6        int n1=str1.length();
7        int n2=str2.length();
8        int min=Math.min(n1,n2);
9        for(int i=min;i>=1;i--){
10            if(n1%i==0 && n2%i==0){
11                return str1.substring(0,i);
12            }
13        }
14        return "";
15        
16    }
17}