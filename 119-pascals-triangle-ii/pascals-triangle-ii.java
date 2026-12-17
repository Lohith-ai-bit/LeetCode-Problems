class Solution {
    public int ncr(int row,int col){
        long res = 1;

        for(int i=0;i<col;i++){
            res=res*(row-i);
            res=res/(i+1);
        }
        return (int)res;
    }
    public List<Integer> getRow(int RowIndex) {
        List<List<Integer>> ans = new ArrayList<>();
        for(int row=0;row<=RowIndex;row++){
            List<Integer> temp = new ArrayList<>();
            for(int col=0;col<=row;col++){
                temp.add(ncr(row,col));
            }
            ans.add(temp);
        }
        return ans.get(RowIndex);
    }
}