class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        if(matrix.length==0 || matrix[0].length==0){
           return new ArrayList<>();
        }   
        List<Integer> order =  new ArrayList<>();
        int top=0;
        int bottom=matrix.length - 1;
        int left = 0;
        int right = matrix[0].length-1;
        while(left<=right && top<=bottom){
           for(int i=left;i<=right;i++){
                order.add(matrix[top][i]);
           } 
           top++;
           for(int j=top;j<=bottom;j++){
                order.add(matrix[j][right]);
           }
           right--;
           if(top<=bottom){
            for(int k=right;k>=left;k--){
                order.add(matrix[bottom][k]);
           }
           bottom--;
        }
            if(left<=right){
                for(int l=bottom;l>=top;l--){
                order.add(matrix[l][left]);
           }
           left++;
            }  
           
        }
        
        return order;
    }
}