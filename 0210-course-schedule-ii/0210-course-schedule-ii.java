class Solution {
    public void bfs(ArrayList<ArrayList<Integer>> adj,ArrayList<Integer> topo){
        int[] indegree=new int[adj.size()];
        for(int i=0;i<adj.size();i++){
            for(int neigh:adj.get(i)){
                indegree[neigh]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<adj.size();i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int node=q.poll();
            topo.add(node);
            for(int neigh:adj.get(node)){
                indegree[neigh]--;
                if(indegree[neigh]==0){
                    q.add(neigh);
                }
            }
        }
    }
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            ArrayList<Integer> ans=new ArrayList<>();
            adj.add(ans);
        }
        for(int i=0;i<prerequisites.length;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
        }
        ArrayList<Integer> ans=new ArrayList<>();
        bfs(adj,ans);
        if(ans.size()==numCourses) {
            int[] order=new int[ans.size()];
            for(int i=0;i<ans.size();i++){
                order[i]=ans.get(i);
            }
            return order;
        }
        return new int[]{};
    }
}