
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        // Give a unique group ID to items with group = -1
        for(int i=0;i<n;i++) {
            if(group[i]==-1) {
                group[i]=m++;
            }
        }

        List<List<Integer>> itemGraph=new ArrayList<>();
        List<List<Integer>> groupGraph=new ArrayList<>();

        for(int i=0;i<n;i++) {
            itemGraph.add(new ArrayList<>());
        }

        for(int i=0;i<m;i++) {
            groupGraph.add(new ArrayList<>());
        }

        int[] itemIndegree=new int[n];
        int[] groupIndegree=new int[m];

        // Build item and group graphs
        for(int i=0;i<n;i++) {
            for(int prev:beforeItems.get(i)) {

                if(group[prev]==group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Topological sort groups
        List<Integer> sortedGroups=topo(groupGraph,groupIndegree);
        if(sortedGroups.size()!=m) {
            return new int[0];
        }

        // Topological sort items
        List<Integer> sortedItems=topo(itemGraph,itemIndegree);
        if(sortedItems.size()!=n) {
            return new int[0];
        }

        // Store sorted items by group
        List<List<Integer>> groupedItems=new ArrayList<>();

        for(int i=0;i<m;i++) {
            groupedItems.add(new ArrayList<>());
        }

        for(int item:sortedItems) {
            groupedItems.get(group[item]).add(item);
        }

        // Combine items according to sorted group order
        int[] ans=new int[n];
        int index=0;

        for(int g:sortedGroups) {
            for(int item:groupedItems.get(g)) {
                ans[index++]=item;
            }
        }

        return ans;
    }

    private List<Integer> topo(List<List<Integer>> graph,int[] indegree) {

        Queue<Integer> q=new LinkedList<>();

        for(int i=0;i<indegree.length;i++) {
            if(indegree[i]==0) {
                q.offer(i);
            }
        }

        List<Integer> result=new ArrayList<>();

        while(!q.isEmpty()) {
            int u=q.poll();
            result.add(u);

            for(int v:graph.get(u)) {
                indegree[v]--;

                if(indegree[v]==0) {
                    q.offer(v);
                }
            }
        }

        return result;
    }
}
