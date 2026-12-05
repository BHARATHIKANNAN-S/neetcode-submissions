class Solution {
    public boolean isAnagram(String s, String t) {
        char ch[]=s.toCharArray();
        char c[]=t.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(c);
        if(ch.length==c.length)
        {
        for(int i=0;i<ch.length;i++)
        {
            if(ch[i]!=c[i])
            {
                   return false;
            }
        }
        }
        else{
            return false;
        }
        
        return true;
    }
}
