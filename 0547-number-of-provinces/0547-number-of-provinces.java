class Solution {
    static void dfs(int[][] mat,boolean[] visited,int u){
        for(int v=0;v<mat.length;v++){
            if(mat[u][v]==1 && !visited[v]){
                visited[v]=true;
                dfs(mat,visited,v);
            }
        }
    }
    public int findCircleNum(int[][] mat) {
        int count=0;
        int n=mat.length;
        boolean[] visited = new boolean[n];
        for(int u=0;u<n;u++){
            if(!visited[u]){
                dfs(mat,visited,u);
                count++;
            }
        }
        return count;
    }
}