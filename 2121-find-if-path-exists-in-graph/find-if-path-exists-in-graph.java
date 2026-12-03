class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i=0;i<edges.length;i++){
            int u = edges[i][0];
            int v = edges[i][1];
            adj.get(u).add(v);
            adj.get(v).add(u);

        
        }

        boolean[] vis = new boolean[n];
        return dfs(source,destination,adj,vis);
    }

    public boolean dfs(int src,int dest,ArrayList<ArrayList<Integer>> adj,boolean[] vis){
        if(src == dest) return true;
        vis[src] = true;
        for(int it:adj.get(src)){
            if(!vis[it]){
                if(dfs(it,dest,adj,vis)) return true;
            }
        }
        return false;
    }
}