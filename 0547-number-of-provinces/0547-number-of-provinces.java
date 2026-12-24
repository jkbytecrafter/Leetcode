class Solution {
    public void dfs(int[][] isConnected,boolean[] vis,int u){
        vis[u]=true;
        for(int v=0;v<isConnected.length;v++){
            if(!vis[v] && isConnected[u][v]==1){
                dfs(isConnected,vis,v);
                vis[v]=true;
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        boolean[] vis=new boolean[isConnected.length];
        int province=0; 
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                dfs(isConnected,vis,i);
                province++;
            }
        }
        return province;
    }
}