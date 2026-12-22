class Solution {
    public void rotate(int[][] matrix) {
        for(int i=0;i<matrix.length;i++){
            for(int j=i+1;j<matrix[i].length;j++){
                int temp=matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i=0;i<matrix.length;i++){
            int p0=0; 
            int p1=matrix[i].length-1;
            while(p0<p1){
                int temp=matrix[i][p0];
                matrix[i][p0]=matrix[i][p1];
                matrix[i][p1]=temp;
                p0++;
                p1--;
        }
    }

    }
}