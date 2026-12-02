import java.util.*;

class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();

        List<List<Integer>> graph=new ArrayList<>();

        for(int i=0;i<n;i++) {
            graph.add(new ArrayList<>());
        }

        for(List<Integer> p:pairs) {
            int a=p.get(0);
            int b=p.get(1);

            graph.get(a).add(b);
            graph.get(b).add(a);
        }

        boolean[] visited=new boolean[n];
        char[] ans=s.toCharArray();

        for(int i=0;i<n;i++) {
            if(visited[i]) {
                continue;
            }

            List<Integer> indexes=new ArrayList<>();
            List<Character> chars=new ArrayList<>();

            Queue<Integer> q=new LinkedList<>();
            q.add(i);
            visited[i]=true;

            while(!q.isEmpty()) {
                int curr=q.poll();

                indexes.add(curr);
                chars.add(s.charAt(curr));

                for(int next:graph.get(curr)) {
                    if(!visited[next]) {
                        visited[next]=true;
                        q.add(next);
                    }
                }
            }

            Collections.sort(indexes);
            Collections.sort(chars);

            for(int j=0;j<indexes.size();j++) {
                ans[indexes.get(j)]=chars.get(j);
            }
        }

        return new String(ans);
    }
}