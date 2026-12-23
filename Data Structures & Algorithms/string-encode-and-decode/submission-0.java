class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<strs.size();i++)
        {
            
            sb.append(strs.get(i));
            sb.append('₹');

        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans=new ArrayList<>();
        int num=0;
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<str.length();i++)
        {
            if(str.charAt(i)!='₹')
            sb.append(str.charAt(i));

            else
            {
                ans.add(sb.toString());
                sb=new StringBuilder("");
            }
            

        }

        return ans;
    }
}
