class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] result = new int[nums.length];
        int positiveindex=0;
        int negativeindex=1;

        for(int value:nums){

            if(value>0){
                result[positiveindex]=value;
                positiveindex+=2;
            }
            else{
                result[negativeindex]=value;
                negativeindex+=2;
            }
        }
        return result;
    }
}