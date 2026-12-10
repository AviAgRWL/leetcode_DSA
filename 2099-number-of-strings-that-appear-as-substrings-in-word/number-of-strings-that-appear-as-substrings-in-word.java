class Solution {
    public int numOfStrings(String[] patterns, String word) {
        int c=0;

        for (int i =0;i<patterns.length;i++)
        {
            int  n =patterns[i].length();
            int l=0,r=l+n;
            while (r<=word.length())
            {
                if(word.substring(l,r).equals(patterns[i])){
                c++;
                break;}
                r++;
                l++;
            }
        }
        return c;
        
    }
}