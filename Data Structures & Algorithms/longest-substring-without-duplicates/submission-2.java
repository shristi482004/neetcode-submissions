class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> set=new HashSet<>();
        int i=0;
        int j=1;
        int n=s.length();
        if(n<=1)
        return n;
        set.add(s.charAt(i));
        

        int len=0;
        int maxlen=0;
        while(i<=j && j<n)
        {
            
            char ch=s.charAt(j);
            while(i<=j && set.contains(ch))
            {
                set.remove(s.charAt(i));
                i++;
                
            }
            set.add(ch);
            maxlen=Math.max(maxlen,j-i+1);
            j++;
        }
        return maxlen;
    }
}
