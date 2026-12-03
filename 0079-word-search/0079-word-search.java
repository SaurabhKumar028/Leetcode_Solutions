class Solution {
    public static boolean helper(int i, int j, int idx , boolean[][]vis,char[][]b,String w){

         if(idx == w.length()) return true;

        if(i < 0 || i >= b.length || j < 0 || j >= b[0].length|| vis[i][j] || b[i][j] != w.charAt(idx)){
            return false;
        }

            vis[i][j] = true;
           boolean found =  helper(i+1,j,idx+1,vis,b,w)||
                            helper(i,j+1,idx+1,vis,b,w)||
                            helper(i-1,j,idx+1,vis,b,w)||
                            helper(i,j-1,idx+1,vis,b,w);
            
     
            vis[i][j] = false;

            return found;

    }
    public boolean exist(char[][] b, String w) {

        boolean [][] vis = new boolean[b.length][b[0].length];

        for(int i = 0 ;i <b.length;i++){
            for(int j = 0;j < b[0].length;j++){
                if(helper(i,j,0,vis,b,w)){
                    return true;
                }
            }
        }

        return false;
        
    }
}