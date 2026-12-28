class Solution {
    public int dfs(ArrayList<ArrayList<Integer>> adj,boolean[] vis,int node){
        vis[node]=true;
        int size=1;
        for(int neigh:adj.get(node)){
            if(!vis[neigh]){
                size+=dfs(adj,vis,neigh);
            }
        }
        return size;
    }
    public long countPairs(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            ArrayList<Integer> temp=new ArrayList<>();
            adj.add(temp);
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }
        boolean[] vis=new boolean[n];
        long result=0;
        long rem=n;
        for(int i=0;i<n;i++){
            if(!vis[i]){
                int size=dfs(adj,vis,i);
                result+=size*(rem-size);
                rem-=size;
            }
        }
        return result;
    }
}