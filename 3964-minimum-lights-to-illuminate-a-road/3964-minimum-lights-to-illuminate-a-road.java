class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int left=Math.max(0,i-lights[i]);
                int right=Math.min(n-1,i+lights[i]);
                diff[left]++;
                diff[right+1]--;
            }
        }
        boolean[] covered= new boolean[n];
        int activeBulbs=0;
        for(int i=0;i<n;i++){
            activeBulbs+=diff[i];
             if (activeBulbs > 0) {
                covered[i] = true;
            }
        }
        int additionalBulbs=0;
        int i=0;
        while(i<n){
            if(!covered[i]){
                additionalBulbs++;
                int bulbPosition=Math.min(n-1,i+1);
                i=bulbPosition+2;
            }
            else{
                i++;
            }
        }
        return additionalBulbs;
    }
}