class Solution {
    public boolean dfs(ArrayList<ArrayList<Integer>> adj,int curr,int[] color,int currColor){
        color[curr]=currColor;
        for(int neigh:adj.get(curr)){
            if(color[neigh]==color[curr]) return false;
            if(color[neigh]==-1){
                int colorNeigh=1-currColor;
                if(dfs(adj,neigh,color,colorNeigh)==false) return false;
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
                if(dfs(adj,i,color,currColor) == false){
                    return false;
                }
            }
        }
        return true;
    }
}