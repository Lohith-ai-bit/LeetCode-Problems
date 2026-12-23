class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);
        backtrack(res,new ArrayList<>(),nums,new boolean[nums.length]);
        return res;   
    }
    private void backtrack(List<List<Integer>> res, ArrayList<Integer> temp, int[] nums , boolean[] flag){
        if(temp.size() == nums.length && !res.contains(temp)){
            
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++ ){
            if(flag[i]){
                continue;
            }
            temp.add(nums[i]);
            flag[i]=true;
            backtrack(res,temp,nums,flag);
            flag[i] = false;
            temp.remove(temp.size()-1);
        }
        
    }
}