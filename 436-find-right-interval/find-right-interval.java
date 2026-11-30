class Solution {
    public int[] findRightInterval(int[][] intervals) {
        int c[]=new int[intervals.length];
        int a =0;boolean t=false;
       
        for (int i =0;i<intervals.length;i++)
        
        { 
             int k =Integer.MAX_VALUE;
            int m =intervals[i][intervals[0].length-1];
            t=false;
            
            for (int j=0;j<intervals.length;j++)
            {
                if (intervals[j][0]>=m)
                {
                    if (intervals[j][0]==m)
                    {
                        c[a]=j;
                        t=true;
                        break;
                    }
                    if (intervals[j][0]<=k)
                    {
                        k=intervals[j][0];
                c[a]=j;
                t=true;
                
                }
                }
                
            }
            if (t)
            a++;
            else {
            c[a]=-1;a++;}
        }
        return c;
    }
}