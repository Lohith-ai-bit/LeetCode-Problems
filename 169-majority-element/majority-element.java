class Solution {
    public int majorityElement(int[] nums) {
        int cand=0;
        int cnt=0;
        for(int i=0;i<nums.length;i++){
            if(cnt==0){
                cand=nums[i];
                cnt=1;
            }
            else if(cand==nums[i]){
                cnt++;
            }
            else{
                cnt--;
            }
        }
        int cnt1=0;
        for(int j=0;j<nums.length;j++){
            if(cand==nums[j]){
                cnt1++;
            }
        }
        if(cnt1>(nums.length)/2){
            return cand;
        }
        return -1;
    }
}