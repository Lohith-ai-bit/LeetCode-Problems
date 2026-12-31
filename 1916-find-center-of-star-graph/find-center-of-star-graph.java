class Solution {
    public int findCenter(int[][] edges) {
        ArrayList<Integer> nn = new ArrayList<>();
        int ans=0;
        nn.add(edges[0][0]);
        nn.add(edges[0][1]);
        for(int i =1;i<edges.length;i++){
            if(nn.contains(edges[i][0])){
                 ans=edges[i][0];
            }
            if(nn.contains(edges[i][1])){
                ans=edges[i][1];
            }
        }
        return ans;
    }
}