class Solution {
    public boolean possibleBipartition(int n, int[][] dislikes) {
        List<List<Integer>> adj = new ArrayList<>();
        

        for(int i =0 ; i<=n ; i++){
            adj.add(new ArrayList<>());
        }

        for(int[]edge : dislikes){
            int u = edge[0];
            int v = edge[1];

            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        int []color = new int[n+1];

        Queue<Integer>q= new LinkedList<>();

        for(int i=1 ; i<=n ; i++){
            if(color[i]!=0){
                continue;
            }
            q.offer(i);
            color[i]=1;

            while(!q.isEmpty()){
                int node = q.poll();

                for(int nei : adj.get(node)){
                    if(color[nei]==0){
                        color[nei] = -color[node];
                        q.offer(nei);
                    }else if(color[nei] == color[node]){
                        return false;
                    }
                }
            }
           
        }
         return true;
    }

}