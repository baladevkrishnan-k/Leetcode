class Solution {
    public static int findParent(int node,int parent[]){
        if(node==parent[node]) return node;
        return parent[node]=findParent(parent[node],parent);
    }public static void union(int pu,int pv,int[] parent,int []rank){
        if(rank[pu]>rank[pv]){
            parent[pv]=pu;
        }else if(rank[pv]>rank[pu]){
            parent[pu]=pv;
        }else{
            parent[pv]=pu;
            rank[pu]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        int[] rank=new int[n];
        int[] parent=new int[n];
        for(int i=0;i<n;i++) parent[i]=i;
        int cables=connections.length;
        if(cables<n-1) return -1;
        for(int[] edge:connections){
            int pu=findParent(edge[0],parent);
            int pv=findParent(edge[1],parent);
            if(pu!=pv){
                union(pu,pv,parent,rank);
            }
        }int c=0;
        for(int i=0;i<n;i++){
            if(parent[i]==i){
                c++;
            }
        }if(c-1<=cables) return c-1;
        return -1;
    }
}