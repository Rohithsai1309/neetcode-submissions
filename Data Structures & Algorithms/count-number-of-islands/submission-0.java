class Solution {
    public boolean isValid(int rw,int cl,char[][] arr,int[][] visited){
        int rowLength=arr.length-1;
        int colLength=arr[0].length-1;
        return (rw>=0 && rw<=rowLength)&&(cl>=0 && cl<=colLength)
            && (visited[rw][cl]==0) && (arr[rw][cl]=='1');
    }

    public void mov(int rw,int cl,char[][] arr,int[][] vis){
        int[] row={0,0,-1,1};
        int[] col={1,-1,0,0};
        vis[rw][cl]=1;
        for(int i=0;i<4;i++){
            if(isValid(rw+row[i],cl+col[i],arr,vis)){
                mov(rw+row[i],cl+col[i],arr,vis);
            }
        }
    }
    public int numIslands(char[][] grid) {
        int[][] visited=new int[grid.length][grid[0].length];
        int islands=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]=='1' && visited[i][j]!= 1){
                    mov(i,j,grid,visited);
                    islands++;
                }
            }
        }
        return islands;
    }
}
