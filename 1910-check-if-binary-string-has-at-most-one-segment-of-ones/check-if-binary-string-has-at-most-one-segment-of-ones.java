class Solution {
    public boolean checkOnesSegment(String s) {
        int c=0;
       for (int i =0;i<s.length();i++)
       {
        if (s.charAt(i)=='1')
        {
            c++;
            if(c>=2)
            return false;
            while (i<s.length() && s.charAt(i)=='1')
            {
                i++;
            }

        }
       }
       return true;
    }
}