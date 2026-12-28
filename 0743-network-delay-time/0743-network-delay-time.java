class Solution {
    public int networkDelayTime(int[][] times,int n,int k){
        ArrayList<ArrayList<ArrayList<Integer>>> adj=new ArrayList<>();
        for(int i=0;i<=n;i++) adj.add(new ArrayList<>());
        for(int i=0;i<times.length;i++){
            int u=times[i][0];
            int v=times[i][1];
            int w=times[i][2];

            adj.get(u).add(new ArrayList<>(Arrays.asList(v,w)));
        }
        PriorityQueue<int[]> pq=new PriorityQueue<>(Comparator.comparingInt(a->a[0]));
        int[] dist=new int[adj.size()];
        Arrays.fill(dist,(int)1e9);
        dist[k]=0;
        pq.add(new int[]{0,k});
        while(!pq.isEmpty()){
            int dis=pq.peek()[0];
            int node=pq.peek()[1];
            pq.poll();
            if(dis>dist[node]) continue;
            for(ArrayList<Integer> it:adj.get(node)){
                int adjNode=it.get(0);
                int edgeWt=it.get(1);
                if(dis+edgeWt<dist[adjNode]){
                    dist[adjNode]=dis+edgeWt;
                    pq.add(new int[]{dist[adjNode],adjNode});
                }
            }
        }
        int maxTime=0;
        for(int i=1;i<=n;i++){
            if(dist[i]==(int)1e9) return -1;
            maxTime=Math.max(dist[i],maxTime);
        }
        return maxTime;
    }
}