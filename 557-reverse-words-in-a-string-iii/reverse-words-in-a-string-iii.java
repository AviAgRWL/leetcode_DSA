class Solution {
    public String reverseWords(String s) {
        String c[]=s.split(" ");
        String m ="";
        for (int i =0;i<c.length;i++)
        {
            String k= new StringBuilder(c[i]).reverse().toString();
            m=m+k;
            if (i==c.length-1)
            break;
             m=m+" ";
            
        }
        return m ;
        
    }
}