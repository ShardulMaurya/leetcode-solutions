class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet <Integer> set = new HashSet<>();
        for(int i = 0; i < nums.length; i++){
            set.add(nums[i]);   
        }
        int longest = 0;

        for(int num : set){
            if(!set.contains(num - 1)){
                int candidate = num;
                int streak = 1;
            
                while(set.contains(candidate + 1)){
                    streak++;
                    candidate++;
                }
                longest = Math.max(longest, streak);
            }

        }
        return longest;
    }
}