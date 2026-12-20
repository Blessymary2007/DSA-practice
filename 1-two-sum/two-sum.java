class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> hashmap=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int c=target-nums[i];
            if(hashmap.containsKey(c)){
                return new int[]{i,hashmap.get(c)};
            }
            hashmap.put(nums[i], i);
        }
        return new int[]{};
    }
}