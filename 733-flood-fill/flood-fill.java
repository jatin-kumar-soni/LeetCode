class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int n=image.length;
        int m=image[0].length;
        int row[]={0,0,1,-1};
        int col[]={1,-1,0,0};
        int checkPixel=image[sr][sc];
        image[sr][sc]=color;
        Queue<pair>q=new LinkedList<>();
        q.add(new pair(sr,sc));
        while(!q.isEmpty()){
            pair p=q.peek();
            int i=p.first;
            int j=p.second;
            q.remove();
             if(image[sr][sc]==checkPixel)
            {
            	return image;
            }
            for(int k=0;k<4;k++)
            {
                int firstRow=i+row[k];
                int firsctCol=j+col[k];
                if(isValid(firstRow,firsctCol,n,m) && image[firstRow][firsctCol]==checkPixel)
                {
                    image[firstRow][firsctCol]=color;
                    q.add(new pair(firstRow,firsctCol));
                }
            }
        }
        return image;
    }
    boolean isValid(int i,int j,int n,int m)
    {
        return i>=0 && i<n && j>=0 && j<m;
    }
}
class pair{
    int first;
    int second;
    pair(int f,int s)
    {
        this.first=f;
        this.second=s;
    }
}