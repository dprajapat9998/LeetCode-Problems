class Solution {
    public long maxProduct(int[] nums) {
        long ans=0;
        int max=-1;
        int max2=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<0){
                nums[i]= -nums[i];
                
            }
            if(nums[i]>=max){
                max2=max;
                max=nums[i];
            }else if(nums[i]>max2 && nums[i]<max){
                max2=nums[i];
            }
        }
        
       
       
        ans = (long)((long)max*(long)max2*(long)Math.pow(10,5));
        return ans;
    }
}