class Solution {
    public int removeDuplicates(int[] nums) {


        int i = 0;
        int j = i + 1;
        while(j < nums.length)
        {
            if(nums[i] == nums[j])
            {
                j++;
                continue;
            }
            i++;
            nums[i] = nums[j];
            j++;


        }


        return i + 1;






        
    }
}