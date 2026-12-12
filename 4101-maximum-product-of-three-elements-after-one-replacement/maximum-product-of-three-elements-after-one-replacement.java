class Solution {
    public long maxProduct(int[] nums) {
        int max1 = 0;
        int max2 = 0; 
        for(int i=0;i<nums.length;i++){
            int m = Math.abs(nums[i]);
            int n = Math.abs(max1);
            if(m>n){
                max2 = max1;
                max1=nums[i];
            }
            else if( Math.abs(max2)<m){
                max2=nums[i];
            }
        }
        long prod = (long)max1*max2;
        if(prod<0){
            prod*=(-100000);
        }
        else{
            prod*=100000;
        }
        return prod;
    }
}