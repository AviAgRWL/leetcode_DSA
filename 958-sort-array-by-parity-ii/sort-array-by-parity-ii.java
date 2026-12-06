class Solution {
    public int[] sortArrayByParityII(int[] nums) {
       int c=0;
        for (int i =0;i<nums.length;i++)
        {
            if (i%2==0)
            {
                if (nums[i]%2==0)
                continue;
                else
                {
                    c=i+1;
                    while (c<nums.length && nums[c]%2!=0){
                        c++;
                    }
                    int t =nums[c];
                    nums[c]=nums[i];
                    nums[i]=t;
                }
            }
            else
            {
                if(nums[i]%2!=0)
                continue;
                else {
                  c=i+1;
                    while (c<nums.length && nums[c]%2==0){
                        c++;
                    }
                    int t =nums[c];
                    nums[c]=nums[i];
                    nums[i]=t;
                }

            }
        }
        return nums;
    }
}