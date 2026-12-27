class Solution {
    public boolean bfs(ArrayList<ArrayList<Integer>> adj,int curr,int[] color,int currColor){
       color[curr]=currColor;
       Queue<Integer> q=new LinkedList<>();
       q.add(curr);
       while(!q.isEmpty()){
        int node=q.poll();
        for(int neigh:adj.get(node)){
            if(color[neigh]==color[node]) return false;
            if(color[neigh]==-1){
                color[neigh]=1-color[node];
                q.add(neigh);
            }
        }
       }
       return true;
    }
    public boolean isBipartite(int[][] graph) {
        int v=graph.length;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<v;i++){
            ArrayList<Integer> temp=new ArrayList<>();
            adj.add(temp);
        }
        for(int i=0;i<v;i++){
            for(int j=0;j<graph[i].length;j++){
                adj.get(i).add(graph[i][j]);
            }
        }
        int[] color=new int[v];
        Arrays.fill(color,-1);
        int currColor=0;
        for(int i=0;i<v;i++){
            if(color[i]==-1){
                if(bfs(adj,i,color,currColor) == false){
                    return false;
                }
            }
        }
        return true;
    }
}