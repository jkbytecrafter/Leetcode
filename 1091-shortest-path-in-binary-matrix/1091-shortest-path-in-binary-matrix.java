class Solution {
    int[][] directions={{1,1},{0,1},{1,0},{0,-1},{-1,0},{-1,-1},{1,-1},{-1,1}};
    public int shortestPathBinaryMatrix(int[][] grid){
        int m=grid.length;
        int n=grid[0].length;
        if(grid[0][0]!=0 || grid[m-1][n-1]!=0) return -1;
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{0,0});
        grid[0][0]=1;
        int steps=1;
        while(!q.isEmpty()){
            int N=q.size();
            while(N-->0){
                int[] curr=q.poll();
                int x=curr[0];
                int y=curr[1];
                if(x==m-1 && y==n-1) return steps;
                for(int[] dir:directions){
                    int nx=x+dir[0];
                    int ny=y+dir[1];
                    if(nx>=0 && nx<m && ny>=0 && ny<n && grid[nx][ny]==0){
                        q.add(new int[]{nx,ny});
                        grid[nx][ny]=1;
                    }
                }
            }
            steps++;
        }
        return -1;
    }
}