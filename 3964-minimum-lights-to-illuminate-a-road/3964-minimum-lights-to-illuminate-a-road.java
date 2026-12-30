class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] diff=new int[n+1];
        int count=0;
        for(int i=0;i<n;i++){
            int v=lights[i];
            if(v>0){
                int left=Math.max(0,i-v);
                int right=Math.min(n-1,i+v);
                diff[left]++;
                diff[right+1]--;
            }
        }
        boolean[] visible=new boolean[n];
        int active=0;
        for(int i=0;i<n;i++){
            active+=diff[i];
            visible[i]=active>0;
        }
        
        int i=0;
        while(i<n){
            if(!visible[i]){
                count++;
                i+=3;
            }
            else{
                i++;
            }
        }
        return count;
}}