class Solution {
    public long hrscalculated(int[] piles,long k)
    {
        long hrs=0;
        for(int i=0;i<piles.length;i++)
        {
            hrs += (piles[i] + k - 1) / k;

        }

        return hrs;
    }
    public int minEatingSpeed(int[] piles, int h) {
        long low=1;
        long max=0;
        long hr=h;
        for(int num:piles)
        max=Math.max(max,num);
        long high=max;
        long ans=0;
        while(low<=high)
        {
            long mid=(high+low)/2;

            if(hrscalculated(piles,mid)<=hr)
            {
                ans=mid;
                high=mid-1;
            }
            else
            low=mid+1;

        }
        return (int)ans;
    }
}
