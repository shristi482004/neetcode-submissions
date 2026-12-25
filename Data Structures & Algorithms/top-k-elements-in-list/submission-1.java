class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
        int[] ans=new int[k];
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums.length;i++)
        map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        for(Map.Entry<Integer,Integer> entry:map.entrySet())
        {
            pq.add(new int[]{entry.getValue(),entry.getKey()});
            while(pq.size()>k)
            pq.poll();
    }
    for(int i=0;i<k;i++)
    {
        ans[i]=pq.poll()[1];
    }
    return ans;
}
}
