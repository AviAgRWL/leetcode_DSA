class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int m =0,c=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        ArrayList <Integer > g = new ArrayList<Integer>();
        for (int i =0;i<nums1.length;i++)
        {
            
            while (m<nums2.length)
            {
                if (nums1[i]==nums2[m])
                {

                    g.add(nums1[i]);
                    
                    
                    m++;
                    break;
                }
                else if (nums1[i]>nums2[m])
                m++;
                else break;
                
            }
           
        }
        int[] arr = g.stream().mapToInt(Integer::intValue).toArray();
        return arr;
        
        
        
    }
}