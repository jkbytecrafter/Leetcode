class Solution {
    public int find(int u,int[] parent,int[] rank){
        if(parent[u]==u) return u;
        return parent[u]=find(parent[u],parent,rank);
    }
    public void union(int u,int v,int[] parent,int[] rank){
        int fu=find(u,parent,rank);
        int fv=find(v,parent,rank);
        if(fu == fv) return ;
        if(rank[fu]<rank[fv]){
            parent[fu]=fv;
        }
        else if(rank[fv]<rank[fu]){
            parent[fv]=fu;
        }
        else{
            parent[fv]=fu;
            rank[fu]++;
        }
    }
    public long countPairs(int n, int[][] edges) {
        int[] parent=new int[n];
        int[] rank=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=0;
        }
        for(int i=0;i<edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            union(u,v,parent,rank);
        }
        Map<Integer,Integer> mpp=new TreeMap<>();
        for(int i=0;i<n;i++){
            int p=find(i,parent,rank);
            mpp.put(p,mpp.getOrDefault(p,0)+1);
        }
        long result=0;
        long rem=n;
        for(Map.Entry<Integer,Integer> entry:mpp.entrySet()){
            int size=entry.getValue();
            result+=size*(rem-size);
            rem-=size;
        }
        return result;
    }
}