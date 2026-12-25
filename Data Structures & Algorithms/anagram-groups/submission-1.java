class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> ans=new ArrayList<>();
        HashMap<String,List<Integer>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
            StringBuilder sb=new StringBuilder("");
            int[] freq=new int[26];
            for(int j=0;j<strs[i].length();j++)
            {
                freq[strs[i].charAt(j)-'a']++;
            }
            for(int j=0;j<26;j++)
            {
                if(freq[j]>0)
                {
                    sb.append((char)(j+'a'));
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
        for(List<Integer> list:map.values())
        {
            List<String> temp=new ArrayList<>();
            for(int i=0;i<list.size();i++)
            {
                temp.add(strs[list.get(i)]);
            }
            ans.add(temp);
        }
        return ans;
    }
}
