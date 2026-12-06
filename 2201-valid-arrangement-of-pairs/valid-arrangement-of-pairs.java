import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj=new HashMap<>();
        Map<Integer, Integer> in=new HashMap<>();
        Map<Integer, Integer> out=new HashMap<>();
        for(int[] p:pairs) {
            int u=p[0],v=p[1];
            adj.computeIfAbsent(u,k->new ArrayDeque<>()).add(v);

            out.put(u,out.getOrDefault(u,0)+1);
            in.put(v,in.getOrDefault(v,0)+1);
        }

        int start=pairs[0][0];

        for(int node:out.keySet()) {
            if(out.get(node)-in.getOrDefault(node,0)==1) {
                start=node;
                break;
            }
        }

        Stack<Integer> st=new Stack<>();
        List<Integer> path=new ArrayList<>();

        st.push(start);

        while(!st.isEmpty()) {
            int node=st.peek();

            if(adj.containsKey(node) && !adj.get(node).isEmpty()) {
                st.push(adj.get(node).poll());
            } else {
                path.add(st.pop());
            }
        }
        Collections.reverse(path);
        int[][] ans=new int[pairs.length][2];
        for(int i=0;i<pairs.length;i++) {
            ans[i][0]=path.get(i);
            ans[i][1]=path.get(i+1);
        }
return ans;
    }
}