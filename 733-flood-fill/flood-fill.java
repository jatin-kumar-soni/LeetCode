class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int checkColor = image[sr][sc];
        image[sr][sc] = color;
        int row[] = { 0, 0, -1, 1 };
        int col[] = { -1, 1, 0, 0 };
        int m = image[0].length;
        int n = image.length;
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(sr, sc));

        while (!q.isEmpty()) {
            pair p=q.peek();
            q.remove();
            int i=p.first;
            int j=p.second;
            if(image[i][j] == checkColor)
            {
                return image;
            }
            for (int k = 0; k < 4; k++) {
                int r = i + row[k];
                int c = j + col[k];
                if (isValid(r, c, n, m) && image[r][c] == checkColor) {
                    image[r][c] = color;
                    q.add(new pair(r,c));
                }
            }
        }
        return image;

    }

    boolean isValid(int i, int j, int r, int c) {
        return i >= 0 && i < r && j >= 0 && j < c;
    }
}
class pair
{
    int first,second;
    pair(int f,int s)
    {
        this.first=f;
        this.second=s;
    }
}