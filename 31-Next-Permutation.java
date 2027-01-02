class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int index = -1 ;
        for(int i = n-2; i >= 0; i--){
            if(nums[i] < nums[i+1]){
                index = i;
                break;
            }
        }
        if(index!=-1){
            for(int j = n-1; j > index; j--){
                if(nums[j] > nums[index]){
                    swap(nums, index, j);
                    break;
                }
            }
        }
        reverse(nums, index + 1, n - 1);  
    }
    private void swap(int[] nums, int a, int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }
    private void reverse(int[] nums, int left, int right){
        while(left < right){
            swap(nums, left, right);
            left++;
            right--;
        }
    }
}