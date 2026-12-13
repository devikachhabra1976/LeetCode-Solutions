class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        Arrays.fill(color,-1);

        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(color[i]==-1){
                q.add(i);
                color[i]=-1;
                while(!q.isEmpty()){
                    int node = q.poll();
                    for(int it:graph[node]){
                        if(color[it]==-1){
                            color[it]=1-color[node];
                            q.add(it);
                        }

                        else if(color[it]==color[node]){
                            return false;
                        }
                    }
                }

            }
        }
        return true;
    }
}