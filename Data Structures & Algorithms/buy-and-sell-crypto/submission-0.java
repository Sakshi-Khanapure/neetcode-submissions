class Solution {
    public int maxProfit(int[] prices) {
        int maxP=0;
        int min=prices[0];
        for(int i=1;i<prices.length;i++)
        {   if(prices[i]<min)min=prices[i];
            if(maxP<prices[i]-min)
            {
                maxP=prices[i]-min;
            }
        }
        return maxP;
    }
}
