class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character, Integer> h=new HashMap<>();
        for(char c:s.toCharArray()){
            h.put(c,h.getOrDefault(c,0)+1);
        }
        int ans=0;
        if(h.size()<=k){
            return 0;
        }
        List<Integer> counts=new ArrayList<>(h.values());
        Collections.sort(counts);
        int toremove=h.size()-k;
        for(int i=0;i<toremove;i++){
            ans+=counts.get(i);
        }
        return ans;
    }
}