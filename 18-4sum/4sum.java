class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        Arrays.sort(nums);
       List<List<Integer>> m= new ArrayList<>();
       
       
        for (int i =0;i<nums.length-3;i++)

        {

            if (i > 0 && nums[i] == nums[i-1])
                continue;
            for (int j =i+1;j<nums.length-2;j++)
            {

            if (j > i+1 && nums[j] == nums[j-1])
                continue;
            long k=(long)target-((long)nums[i]+nums[j]);
            int left=j+1;
            int right=nums.length-1;
            while (left<right)
            {
               long c=(long)nums[left]+nums[right];
                if(c==k)
                {
                    List<Integer> n= new ArrayList<>();
                    n.add (nums[i]);
                    n.add(nums[j]);
                    n.add(nums[left]);
                    n.add(nums[right]);
                    m.add(n);
                    left++;
                    right--;
                      while (left < right && nums[left] == nums[left-1])
                            left++;

                        while (left < right && nums[right] == nums[right+1])
                            right--;
                    
                }
                else if (c>k)
                right--;
                else left++;
            }
            }
            
        }
        return m;
        
    }
}