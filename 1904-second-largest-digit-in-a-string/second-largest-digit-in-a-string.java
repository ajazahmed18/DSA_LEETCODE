class Solution {
    public int secondHighest(String s) {
        HashSet<Integer>set=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                set.add(ch-'0');
            }

        }
        ArrayList<Integer>list=new ArrayList<>(set);
  Collections.sort(list);
        if(list.size()<2)
        return -1;

        return list.get(list.size()-2);
    }
}