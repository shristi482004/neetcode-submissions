class Solution {
    public String minWindow(String s, String t) {
        if(t.length()==0)
        return "";
        HashMap<Character,Integer> mapT=new HashMap<>();
        HashMap<Character,Integer> mapS=new HashMap<>();
        for(char c:t.toCharArray())
        mapT.put(c,mapT.getOrDefault(c,0)+1);
        int l=0;
        int minlen=Integer.MAX_VALUE;
        int need=mapT.size();
        int have=0;
        int start=0;
        for(int r=0;r<s.length();r++)
        {
            char ch=s.charAt(r);
            mapS.put(ch,mapS.getOrDefault(ch,0)+1);
            if(mapT.containsKey(ch) && mapS.get(ch).intValue()==mapT.get(ch).intValue())
            have++;

            while(have==need && l<=r)
            {
                if((r-l+1)<minlen)
                {
                    minlen=r-l+1;
                    start=l;
                }

                char leftchar=s.charAt(l);
                mapS.put(leftchar,mapS.getOrDefault(leftchar,0)-1);

                if(mapT.containsKey(leftchar) 
                &&        
                mapS.get(leftchar).intValue()<mapT.get(leftchar).intValue()) 
                have--;

                l++;
            }
        }
        return minlen==Integer.MAX_VALUE?"":s.substring(start,start+minlen);
    }
}
