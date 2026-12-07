// Last updated: 12/7/2026, 11:43:52 AM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minprice=prices[0];
4        int maxprofit=0;
5        for(int i=1;i<prices.length;i++){
6            if(prices[i]<minprice){
7                minprice=prices[i];
8            }
9            else{
10                int profit=prices[i]-minprice;
11                if(maxprofit<profit){
12                    maxprofit=profit;
13                }
14            }
15        }
16            return maxprofit;
17            
18        }
19
20        
21    }
22