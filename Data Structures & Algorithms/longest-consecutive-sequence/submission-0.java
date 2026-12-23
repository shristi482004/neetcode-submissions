class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int num:nums)
        set.add(num);
        int len=0;
        int maxlen=0;
        for(int i=0;i<nums.length;i++)
        {
            int num=nums[i];
            if(!set.contains(nums[i]-1))
            {
                len=1;
                while(set.contains(num+1))
                {
                    len++;
                    num=num+1;
                }
                maxlen=Math.max(len,maxlen);
            }
        }
        return maxlen;
    }
}
