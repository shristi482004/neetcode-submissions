class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder("");
        for(String s:strs)
        {
            sb.append(s.length()+"#");
            sb.append(s);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        int i=0;
        int n=str.length();
        int j=0;
        List<String> ans=new ArrayList<>();
        while(i<n)
        {
            j=i+1;
           while(str.charAt(j)!='#')
            {
                j++; 
            }
        int len=Integer.parseInt(str.substring(i,j));
        ans.add(str.substring(j+1,j+len+1));
        i=j+len+1;
           
        }
        return ans;
    }
}
