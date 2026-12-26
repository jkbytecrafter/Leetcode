
class Solution {
    public static boolean dfs(ArrayList<ArrayList<Integer>> adj,
                              boolean[] vis,boolean[] pathVis,
                              int node,Stack<Integer> st){

        vis[node]=true;
        pathVis[node]=true;

        for(int neigh:adj.get(node)){
            if(!vis[neigh]){
                if(dfs(adj,vis,pathVis,neigh,st)){
                    return true;
                }
            }
            else if(pathVis[neigh]){
                return true;
            }
        }

        pathVis[node]=false;
        st.push(node);

        return false;
    }

    public static ArrayList<Integer> topoSort(
            ArrayList<ArrayList<Integer>> adj,
            ArrayList<Integer> topo){

        int v=adj.size();

        boolean[] vis=new boolean[v];
        boolean[] pathVis=new boolean[v];

        Stack<Integer> st=new Stack<>();

        for(int i=0;i<v;i++){
            if(!vis[i]){
                if(dfs(adj,vis,pathVis,i,st)){
                    return new ArrayList<>();
                }
            }
        }

        while(!st.isEmpty()){
            topo.add(st.pop());
        }

        return topo;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites){

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            ArrayList<Integer> ans=new ArrayList<>();
            adj.add(ans);
        }

        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }

        ArrayList<Integer> ans=new ArrayList<>();

        ans=topoSort(adj,ans);

        if(ans.size()==numCourses){
            int[] order=new int[ans.size()];

            for(int i=0;i<ans.size();i++){
                order[i]=ans.get(i);
            }

            return order;
        }

        return new int[]{};
    }
}
