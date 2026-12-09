// Last updated: 12/9/2026, 12:08:20 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int [] r=new int [gain.length+1];
4        int sum=0;
5        r[0]=0;
6            for(int i=0;i<gain.length;i++){
7                sum+=gain[i];
8                r[i+1]=sum;     
9            }
10            int max=0;
11            for(int i=0;i<r.length;i++){
12                if(r[i]>max)
13                  max=r[i];
14            }
15            return max;
16        
17    }
18}