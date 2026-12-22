import java.util.HashSet;

class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> nums1=new HashSet<Integer>();
        int n=nums.length;
        boolean value=false;

        for(int i=0;i<n;i++)
        {
            if(nums1.contains(nums[i]))
            {
                value=true;
            }
            nums1.add(nums[i]);
        }

        return value;
        
    }
}