class Solution {
    public int maxProfit(int[] prices) {
        int maxprof=0;
        int minprice=Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++)
        {
             minprice=Math.min(minprice,prices[i]);
            maxprof=Math.max(maxprof,prices[i]-minprice);
        }
        return maxprof;
    }
}
