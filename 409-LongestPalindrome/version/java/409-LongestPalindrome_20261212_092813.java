// Last updated: 12/12/2026, 9:28:13 AM
1class Solution {
2    public int longestPalindrome(String s) {
3        int [] freq=new int[256];
4        int r=0;
5        for(int i=0;i<s.length();i++){
6            char ch=s.charAt(i);
7            freq[ch]++;
8        }
9        int count=0;
10        int even =0;
11        
12        for(int i=0;i<256;i++){
13
14            if(freq[i]%2==0){
15                count+=freq[i];
16            }
17            else{
18                count+=freq[i]-1;
19                even=1;
20            }
21        }
22        
23        
24        return count+even ;
25        
26    }
27}