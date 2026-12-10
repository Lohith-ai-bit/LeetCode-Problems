class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> hashed = new HashMap<>();
       for(int i=0;i<nums.length;i++){
            hashed.put(nums[i],i);            
       }

       for(int j=0;j<operations.length;j++){
            if(hashed.containsKey(operations[j][0])){
                nums[hashed.get(operations[j][0])]=operations[j][1];
                hashed.put(operations[j][1], hashed.get(operations[j][0]));
                hashed.remove(operations[j][0]);
            }
       }

    return nums;
    }
}