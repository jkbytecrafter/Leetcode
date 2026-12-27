class Solution {
    public int find(int u,int[] parent,int[] rank){
        if(parent[u]==u){
            return u;
        }
        return parent[u]=find(parent[u],parent,rank);
    }
    public void union(int u,int v,int[] parent,int[] rank){
        int pu=find(u,parent,rank);
        int pv=find(v,parent,rank);
        if(pu==pv) return;
        if(rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if(rank[pv]<rank[pu]){
            parent[pv]=pu;
        }
        else{
            parent[pv]=pu;
            rank[pu]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        int ne=connections.length;
        if(ne<n-1) return -1;
        int[] parent=new int[n];
        int[] rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=0;
        }
        int components = n;
        for(int i=0;i<connections.length;i++){
            if(find(connections[i][0],parent,rank) != find(connections[i][1],parent,rank)){
                union(connections[i][0],connections[i][1],parent,rank);
                components--;
            }
        }
        return components-1;
    }
}