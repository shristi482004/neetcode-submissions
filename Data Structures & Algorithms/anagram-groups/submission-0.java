class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        HashMap<String,List<Integer>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
            if(strs[i].length()==0)
            {
                if(!map.containsKey(""))
                {
                List<Integer> temp=new ArrayList<>();
                temp.add(i);
                map.put("",temp);
                }
                else
                map.get("").add(i);

                continue;
                
            }
            

            int[] freq=new int[26];
            for(int j=0;j<strs[i].length();j++)
            {
                freq[strs[i].charAt(j)-'a']++;
            }
            StringBuilder sb=new StringBuilder("");
            for(int j=0;j<26;j++)
            {
                if(freq[j]>0)
                {
                    char ch=(char)(j+'a');
                    sb.append(ch);
                    sb.append(freq[j]);
                }
            }
            
            if(!map.containsKey(sb.toString()))
            {
                List<Integer> temp=new ArrayList<>();
                temp.add(i);
                map.put(sb.toString(),temp);
            }
            else
            map.get(sb.toString()).add(i);
        }
        for(List<Integer> it:map.values())
        {
            List<String> temp=new ArrayList<>();
            for(int i=0;i<it.size();i++)
            temp.add(strs[it.get(i)]);
            ans.add(temp);

        }
        return ans;
    }
}
