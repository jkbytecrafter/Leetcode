class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0];
        int b=edges[0][1];
        int ca=1,cb=1;
        for(int i=1;i<edges.length;i++){
            if(a==edges[i][0] || a==edges[i][1]) ca++;
            if(b==edges[i][0] || b==edges[i][1]) cb++;
        }
        return ca==edges.length?a:b;
    }
}