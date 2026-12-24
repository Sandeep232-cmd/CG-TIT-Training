public class SprialMatrix {
    public static void main(String[] args){
      int[][] g = {{1,2,3},{4,5,6},{7,8,9}};
      int top = 0, bottom = g.length-1;
      int left = 0, right = g[0].length-1;

      while(top <= bottom && left <= right){
        for(int j = left; j <= right; j++)
            System.out.print(g[top][j] + " ");
        top++;

        for(int i = top; i <= bottom; i++)
            System.out.print(g[i][right]+" ");
        right--;

        if(top <= bottom){
            for(int j = right; j >= left; j--)
                System.out.print(g[bottom][j]+" ");
            bottom--;
        }

        if(left <= right){
            for(int i = bottom; i>= top; i--)
                System.out.print(g[i][left]+" ");
            left++;
        }
      }
    }
}
