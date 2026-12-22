class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        int max = 0;

        for(char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);

            max = Math.max(max, map.get(c));
        }

        ArrayList<Integer> list = new ArrayList<>(map.values());
        Collections.sort(list);

        int ans = 0;

        for(int i = 0; i < list.size() - k; i++) {
            ans += list.get(i);
        }

        return ans;
    }
}