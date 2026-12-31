class Solution {
    public int findCenter(int[][] edges) {
        int n= edges.length;
        int pot1= edges[0][0], pot2= edges[0][1];
        int center;

        if(edges[1][0]==pot1 || edges[1][1]==pot1)
            return pot1;
        return pot2;
    }
}