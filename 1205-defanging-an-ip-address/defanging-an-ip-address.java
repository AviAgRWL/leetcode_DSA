class Solution {
    public String defangIPaddr(String address) {
       char a[]= address.toCharArray();
       int c=0;
       String s="";
       while(a.length>c)
       {
        if(a[c]=='.')
        s=s+"[" +"."+ "]";
        else 
        s=s+a[c];
        c++;
       }
       return s;
        
    }
}