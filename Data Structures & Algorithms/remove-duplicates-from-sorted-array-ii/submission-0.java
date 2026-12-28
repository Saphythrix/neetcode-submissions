class Solution {
    public int removeDuplicates(int[] nums) {
        int count=0;
        int o=0,cm=0;
        
        while (o < nums.length) {
            if (cm < 2 || nums[o] != nums[cm - 2]) {
                nums[cm] = nums[o];
                cm++;
                count++;
            }
            o++;
        }
        
        return count;
    }
}