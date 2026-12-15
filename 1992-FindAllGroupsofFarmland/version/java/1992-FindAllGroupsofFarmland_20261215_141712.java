// Last updated: 12/15/2026, 2:17:12 PM
1class Solution {
2    public int[][] findFarmland(int[][] land) {
3        ArrayList<int[]> list = new ArrayList<>();
4        for(int i = 0;i<land.length;i++){
5            for(int j =0;j<land[0].length;j++){
6                if(land[i][j]==1){
7                    Pair p = dfs(land,i,j);
8                    list.add(new int[]{i,j,p.x,p.y});
9                }
10            }
11        }
12        int[][] ans = new int[list.size()][];
13        int k=0;
14        for(int[] j : list){
15            ans[k++]=j;
16        }
17        return ans;
18    }
19    private Pair dfs(int[][] land, int i, int j){
20        if(i<0 || j<0 || i>=land.length || j>=land[0].length || land[i][j]==0){
21            return null;
22        }
23        land[i][j]=0;
24        Pair x = dfs(land,i+1,j);
25        Pair y = dfs(land,i,j+1);
26        if(x==null && y==null){
27            return new Pair(i,j);
28        }
29        else if(x!=null){
30            return x;
31        }
32        return y;
33    }
34    class Pair{
35        int x;
36        int y;
37        Pair(int x, int y){
38            this.x = x;
39            this.y = y;
40        }
41    }
42}