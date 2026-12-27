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
    public boolean equationsPossible(String[] equations) {
        int[] parent=new int[26];
        int[] rank=new int[26];
        for(int i=0;i<26;i++){
            parent[i]=i;
            rank[i]=0;
        }
        for(String s:equations){
            if(s.charAt(1) == '='){
                union(s.charAt(0)-'a',s.charAt(3)-'a',parent,rank);
            }
        }
        for(String s:equations){
            if(s.charAt(1) == '!'){
                char first=s.charAt(0);
                char second=s.charAt(3);
                int pf=find(first-'a',parent,rank);
                int ps=find(second-'a',parent,rank);
                if(pf==ps) return false;
            }
        }
        return true;
    }
}