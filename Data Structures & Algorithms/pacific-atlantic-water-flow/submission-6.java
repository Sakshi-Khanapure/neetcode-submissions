class Solution {
    int m,n;
    int[][] direction={{-1,0},{1,0},{0,-1},{0,1}};
    int[][] height;

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        this.height=heights;
        m=height.length;
        n=height[0].length;
        boolean[][] pacific=new boolean[m][n];
        boolean[][] atlantic=new boolean[m][n];
        for(int c=0;c<n;c++){dfs(0,c,pacific);}
        for(int r=0;r<m;r++){dfs(r,0,pacific);}
        for(int c=0;c<n;c++){dfs(m-1,c,atlantic);}
        for(int r=0;r<m;r++){dfs(r,n-1,atlantic);}

       List<List<Integer>> res=new ArrayList<>();
       for(int r=0;r<m;r++)
       {
        for(int c=0;c<n;c++)
        {
            if(pacific[r][c]&&atlantic[r][c])
            {
                res.add(Arrays.asList(r,c));
            }
        }
       }
       return res;

    }

    public void dfs(int r,int c, boolean[][] arr){
        arr[r][c]=true;
        for(int[] dir:direction)
        {
            int nr=r+dir[0];
            int nc=c+dir[1];
            if(nr>=0 && nc>=0 && nr<m && nc<n && !arr[nr][nc] &&height[nr][nc]>=height[r][c])
            {
                dfs(nr,nc,arr);
            }
        }
    }
}
