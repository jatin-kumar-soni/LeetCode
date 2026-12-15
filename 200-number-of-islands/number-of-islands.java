class Solution {
    public int numIslands(char[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int c=0;
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<m;j++)
            {
                if(grid[i][j] == '1')
                {
                    dfs(grid,i,j,m,n);
                    c++;
                }
             
            }
        }
        return c;
    }
    void dfs(char[][] grid,int i,int j,int m,int n)
    {
        grid[i][j]='0';
        int row[]={0,0,1,-1};
        int col[]={1,-1,0,0};
        for(int k=0;k<4;k++)
        {
            int r=i+row[k];
            int c=j+col[k];
            if(isValid(r,c,m,n) && grid[r][c] == '1')
            {
                dfs(grid,r,c,m,n);
            }
        }
    }
    boolean isValid(int i,int j,int m, int n)
    {
        return i>=0 && i<n && j>=0 && j<m;
    }
}