class Solution {
    public String restoreString(String s, int[] indices) {
        char a [] = new char[s.length()];
        String k="";
        for (int i =0;i<s.length();i++)
        {
            char c =s.charAt(i);
            a[indices[i]]=c;

        }
        for (int i=0;i<s.length();i++)
        k+=a[i];
        return k ;
    }
}