class Solution {
    public int findContentChildren(int[] g, int[] s) {
        int m =0,c=0;
        Arrays.sort(g);
        Arrays.sort(s);
        for (int i =0;i<g.length;i++)
        {
            while (m<s.length)
            {
                if (g[i]<=s[m])
                {

                    
                    c++;
                    m++;
                    break;
                }
                m++;
                
            }
            if (m>=s.length)
            break;
        }
        return c;
        
    }
}