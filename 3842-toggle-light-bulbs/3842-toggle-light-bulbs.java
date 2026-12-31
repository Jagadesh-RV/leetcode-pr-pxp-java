class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> h=new HashMap<>();
        List<Integer> ans=new ArrayList<>();
        for(int i:bulbs){
            h.put(i,h.getOrDefault(i,0)+1);
        }
        for (Map.Entry<Integer, Integer> entry : h.entrySet()) {
            int bulb = entry.getKey();
            int count = entry.getValue();

            if (count % 2 == 1) { 
                ans.add(bulb);
                }
        }
        Collections.sort(ans);
        return ans;
        
    }

}