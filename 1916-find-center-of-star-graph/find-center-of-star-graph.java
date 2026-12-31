class Solution {
    public int findCenter(int[][] edges) {
        int a=edges[0][0];
        int b=edges[0][1];
        int ca=0,cb=0;
        for(int i=1;i<edges.length;i++){
                if(edges[i][0]==a){
                    ca++;
                }else if(edges[i][1]==a){
                    ca++;
                }
                else if(edges[i][0]==b){
                    cb++;  
                }
                else if(edges[i][1]==b){
                   cb++; 
                }
        }
        if(ca==edges.length-1){
            return a;
        }else if(cb==edges.length-1){
            return b;
        }
        return 0;
    }
}