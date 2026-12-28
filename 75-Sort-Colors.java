class Solution {
    public void sortColors(int[] nums) {
        int i = 0;
        int j = 0;
        while(i<nums.length){
            if(nums[i]==0){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
                i++;
            }
            else{
                i++;
            }
        }
        i = j;
        while(i<nums.length){
            if(nums[i]==1){
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
                j++;
                i++;
            }
            else{
                i++;
            }
        }

    }
}