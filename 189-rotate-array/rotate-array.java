class Solution {
    public void rotate(int[] nums, int k) {
        int[] arr=new int[nums.length];
        int c=0;
        k=k%nums.length;
        while(c+1<=k){
            arr[c]=nums[nums.length-k+c];
            c++;
        }
        int j=0;
        for(int i=c;i<nums.length;i++){
            arr[i]=nums[j];
            j++;
        }
        for(int i=0;i<nums.length;i++){
            nums[i]=arr[i];
        }
        
    }
}