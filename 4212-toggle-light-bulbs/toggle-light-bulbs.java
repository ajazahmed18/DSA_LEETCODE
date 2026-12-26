class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
            ArrayList<Integer>ans=new ArrayList<>();
            for(int x:bulbs){
                if(ans.contains(x)){
                    ans.remove(Integer.valueOf(x));
                    continue;
                }
                ans.add(x);
                
            }
            Collections.sort(ans);
        return ans;
    }
}