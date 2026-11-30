class Solution {
    int max = Integer.MIN_VALUE;
    public int solution(int k, int[][] dungeons) {
        
       boolean[] visited = new boolean[dungeons.length];
       dfs(k, dungeons, visited, 0);
       return max;
    }
    public void dfs(int currentHp, int[][] dungeons, boolean[] visited, int count){
        max = Math.max(max, count);
        for(int i=0; i<dungeons.length; i++){
            int require = dungeons[i][0];
            int cost = dungeons[i][1];
            
            if(visited[i] || currentHp<require )
                continue;
            visited[i] = true;
            dfs(currentHp-cost, dungeons, visited, count+1);
            visited[i] = false;
        }
    }
}
