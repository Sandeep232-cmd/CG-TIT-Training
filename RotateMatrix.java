import java.util.Arrays;
public class RotateMatrix {
    public static void main(String[] args){
      int[][] g = {{1,2,3},{4,5,6,},{7,8,9}};
      int n = g.length;

      for(int i = 0; i<n; i++){
        for(int j = i+1; j < n; j++){
            int temp = g[i][j];
            g[i][j] = g[j][i];
            g[j][i] = temp;
        }
      }

      for(int i = 0; i<n; i++){
        for(int j = 0; j < n/2; j++){
            int temp = g[i][j];
            g[i][j] = g[i][n-1-j];
            g[i][n-1-j] = temp;
        }
      }

      System.out.print("Rotated 90 Clockwise: ");
      for(int[] row : g)
        System.out.print(Arrays.toString(row));
    }
}
