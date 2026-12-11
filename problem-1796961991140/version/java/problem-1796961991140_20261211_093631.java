// Last updated: 12/11/2026, 9:36:31 AM
1class Solution {
2    public boolean isPalindrome(String s) {
3        int left=0;
4        int right=s.length()-1;
5        s=s.toLowerCase();
6        while(left<=right)
7        {
8            if(!Character.isLetterOrDigit(s.charAt(left))){
9                left++;
10            }
11            else if(!Character.isLetterOrDigit(s.charAt(right))){
12                right--;
13            }
14            else{
15                if(s.charAt(left)!=s.charAt(right)){
16                    return false;
17                }
18                left++;
19                right--;
20            }
21         
22        }return true;
23        
24        
25    }
26}