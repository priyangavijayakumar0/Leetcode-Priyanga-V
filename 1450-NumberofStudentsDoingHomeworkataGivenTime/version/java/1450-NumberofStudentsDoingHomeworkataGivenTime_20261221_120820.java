// Last updated: 12/21/2026, 12:08:20 PM
1class Solution {
2    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
3        int c=0;
4        for(int i=0;i<startTime.length;i++){
5
6            if(startTime[i]<=queryTime && queryTime<=endTime[i]){
7                c++;
8            }
9        }
10        return c;
11        
12    }
13}