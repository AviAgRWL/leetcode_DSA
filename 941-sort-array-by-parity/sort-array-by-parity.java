class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int left=0,right=nums.length-1;
        outer:
         while (left<right)
        {
            if (nums[left]%2!=0)
            {
                while (nums[right]%2!=0)
                {
                    right--;
                    if(right<left)
                    break outer;
                    
                    
                
            }
            
            
            
            int t =nums[right];
            nums[right]=nums[left];
            nums[left]=t;
            left++;
            right--;

            
        }
        else
        left++;
        
    }
    return nums;
}
}