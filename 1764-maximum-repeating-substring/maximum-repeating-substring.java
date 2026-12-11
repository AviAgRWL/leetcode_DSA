class Solution {
    public int maxRepeating(String sequence, String word) {
        int c=0,g=0;
        for (int i =0;i<=sequence.length()-word.length();i++)
        {
            String  m =sequence.substring(i,i+word.length());
            if(word.equals(m))
            {c=0;
            int k=i;
            while (k<=sequence.length()-word.length() && word.equals(m))
            {
                k=k+word.length();
               
                c++;
                if (k+ word.length() <= sequence.length())
        m = sequence.substring(k, k + word.length());

            
            }
            if (c>g)
            g=c;
        }
        }
        
        return g;
        }

    
}