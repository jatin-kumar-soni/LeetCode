class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int checkColor=image[sr][sc];
        dfs(image,sr,sc,color,checkColor);
        return image;
    }
    void dfs(int[][] image, int sr, int sc, int color,int checkColor)
    {
        image[sr][sc]=color;
        if(image[sr][sc]==checkColor)
        {
            return;
        }
        int row[]={0,0,-1,1};
        int col[]={-1,1,0,0};
        for(int k=0;k<4;k++)
        {
            int r=sr+row[k];
            int c=sc+col[k];
            if(isValid(r,c,image[0].length,image.length) && image[r][c]==checkColor)
            {
                dfs(image,r,c,color,checkColor);
            }
        }
    }
    boolean isValid(int i,int j,int m,int n)
    {
        return i>=0 && i<n && j>=0 && j<m;
    }
}