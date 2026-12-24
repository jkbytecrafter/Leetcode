class Solution {
    public int[] findDegrees(int[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[] deg=new int[n];
        Arrays.fill(deg,0);
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]==1){
                    deg[i]++;
                }
            }
        }
        return deg;
    }
}