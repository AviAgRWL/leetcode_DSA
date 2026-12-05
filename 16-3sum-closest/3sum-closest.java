class Solution {
    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);
        int left=0,right=0,s=0,g=nums[0]+nums[1]+nums[2];
        for (int i =0;i<nums.length;i++)
        {
            left=i+1;
            right=nums.length-1;
            while(left<right)
            {
               
            s=nums[i]+nums[left]+nums[right];
            if (s>target)
            right--;
            else if(s<target)
            left++;
            else if (s==target)
            return s;
            if (Math.abs(target-s)<Math.abs(target-g))
            g=s;
            
            }
            
            

        }
        return g;
        
    }
}