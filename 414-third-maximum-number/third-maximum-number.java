class Solution {
    public int thirdMax(int[] nums) {
      Arrays.sort(nums);
        int c=1,b=nums.length-1;
       
            
            while (c<3)
            {
                if (b-1<0)
                break;
                if( nums[b]==nums[b-1])
                {b--;

                }
                else{
                c++;b--;
            }}
            if (c==3)
            return nums[b];
            else
            return nums[nums.length-1];

       
        
    }
}