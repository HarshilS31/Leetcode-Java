class Solution {
    public int findCenter(int[][] edges) {
        int a = edges[0][0];
        int b = edges[0][1];
        int x = edges[1][0];
        int y = edges[1][1];
        if(x==a || y==a) return a;
        else return b;
        

    }
}