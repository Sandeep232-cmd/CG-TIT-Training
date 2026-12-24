public class SaddlePoint {
    public static void main(String[] args){
        int[][] g = {{3,7,8},{9,11,13},{15,16,17}};
        boolean found = false;

        for(int i = 0; i<g.length; i++){
            int minCol = 0;
            for(int j = 1; j<g[i].length; j++){
                if (g[i][j] < g[i][minCol])
                    minCol = j;
            }

            boolean isMax = true;
            for(int k = 0; k<g.length; k++){
                if(g[k][minCol] > g[i][minCol]){
                    isMax = false;
                    break;
                }
            }

            if(isMax){
                System.out.println("Saddle Point: " + g[i][minCol] + "at (Row" + (i+1) + " ,Col" + (minCol +1) + ")");
                found = true;
            }
        }

        if(!found)
            System.out.println("No Saddle point");
    }
}
