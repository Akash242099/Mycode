class Solution {
    public long maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE,max2=Integer.MIN_VALUE,max3=Integer.MIN_VALUE;
        int mini1=Integer.MAX_VALUE,mini2=Integer.MAX_VALUE,mini3=Integer.MAX_VALUE;
        for(int i=0;i<nums.length;i++){
            if(max1<nums[i]){
                max3=max2;
                max2=max1;
                max1=nums[i];
            }
            else if(max2<nums[i]){
                max3=max2;
                max2=nums[i];
            }
            else if(max3<nums[i]){
                max3=nums[i];
            }

            if(nums[i]<mini1){
                mini3=mini2;
                mini2=mini1;
                mini1=nums[i];
            }
            else if(nums[i]<mini2){
                mini3=mini2;
                mini2=nums[i];
            }
            else if(nums[i]<mini3){
                mini3=nums[i];
            }
        }
        
        long p=max1*max2*max3;
        long q=max1*mini1*mini2;


    long ans = Math.max((long)max1*max2*100000, Math.max((long)mini1*mini2*100000, Math.max((long)max1*mini1*-100000, (long)max1*max2*max3)));
    return ans;
    }
}



//-8 -7 -6 -5 -4 -3 -2 -1 0 1 2 3 4 5 6 7 8 9