class Solution {
    public int maxSubArray(int[] nums) {
        int curr=0;
        int max=nums[0];
        int currmax=0;
        for(int i=0;i<nums.length;i++){
            currmax=curr+nums[i];
            if(currmax>nums[i]){
            curr+=nums[i];
            }
            else{
                curr=nums[i];
            }
            
            max=Math.max(curr,max);
            
        }
        return max;
    }
}