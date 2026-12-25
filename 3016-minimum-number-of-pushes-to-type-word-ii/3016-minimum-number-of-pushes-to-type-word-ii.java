class Solution {
    public int minimumPushes(String word) {
        int[] f=new int[26];
        for(char c:word.toCharArray()){
            f[c-'a']++;
        }
        Arrays.sort(f);
        int t=0;
        for(int i=0;i<26;i++){
            int count=f[25-i];
            if(count == 0){
                break;
            }
            t+=count*(i/8+1);
        }
        return t;
    }
}
