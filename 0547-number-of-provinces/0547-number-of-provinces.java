class Solution {
    public void dfs(ArrayList<ArrayList<Integer>> adj,boolean[] vis,int node){
        vis[node]=true;
        for(int neighbour:adj.get(node)){
            if(!vis[neighbour]){
                dfs(adj,vis,neighbour);
                vis[neighbour]=true;
            }
        }
    }
    public int findCircleNum(int[][] isConnected) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<ArrayList<Integer>>();
        for(int i=0;i<isConnected.length;i++){
            ArrayList<Integer> temp=new ArrayList<>();
            adj.add(temp);
        }
        for(int i=0;i<isConnected.length;i++){
            for(int j=0;j<isConnected[0].length;j++){
                if(isConnected[i][j]==1){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }
        boolean[] vis=new boolean[isConnected.length];
        int province=0; 
        for(int i=0;i<isConnected.length;i++){
            if(!vis[i]){
                dfs(adj,vis,i);
                province++;
            }
        }
        return province;
    }
}