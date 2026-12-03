class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int checkColor=image[sr][sc];
        image[sr][sc]=color;
        fillColor(image,sr,sc,color,checkColor);
        return image;
        
    }
    public void fillColor(int[][] image, int i, int j, int color,int checkColor)
    {
        image[i][j]=color;
        if(image[i][j]==checkColor)
        {
            return ;
        }
        int row[]={0,0,-1,1};
        int col[]={-1,1,0,0};
        for(int k=0;k<4;k++)
        {
            int r=i+row[k];
            int c=j+col[k];
            if(isValid(r,c,image.length,image[0].length) && image[r][c]==checkColor)
            {
                fillColor(image,r,c,color,checkColor);
            }
        }
    }
    public boolean isValid(int i,int j, int n,int m)
    {
        return i>=0 && i<n && j>=0 && j<m;
    }
}