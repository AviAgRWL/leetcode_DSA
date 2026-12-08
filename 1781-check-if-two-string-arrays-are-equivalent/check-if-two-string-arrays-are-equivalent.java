class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        
        String k = String.join("",word1);
         String k1 = String.join("",word2);
         if (k.equals(k1))
         return true;
         else 
         return false;

    }
}