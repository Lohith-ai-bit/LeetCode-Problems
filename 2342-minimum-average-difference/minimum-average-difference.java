class Solution {
    public int minimumAverageDifference(int[] nums) {
        int length = nums.length;
        long ans=Integer.MAX_VALUE;
        int index =0;
            long fornt =0;
            long back=0;
            long total = 0;
            for(int num : nums){
                back+= num;
                
            }
            for(int i=0;i<length;i++){
                fornt += nums[i];
                back-=nums[i];

                long forntavg=fornt/(i+1);
                long backavg=(i==length-1)? 0 : back/(length - i - 1);
                total=Math.abs(forntavg-backavg);

                if(total < ans){
                ans = total;
                index = i;
            }
            }
            
            
           
            
        
        return index;
    }
}