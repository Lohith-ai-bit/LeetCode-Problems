class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count=0;
         int innercount=0;
        for(int i=0;i<nums.length;i++){
           
            if(nums[i]==0){
               innercount=0; 
            }
            else{
                innercount+=1;
            }
            count=Math.max(count,innercount);
        }
        return count;
    }
}