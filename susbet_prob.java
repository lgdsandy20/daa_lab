import java.util.*;

public class susbet_prob {
	public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements");
        int n = sc.nextInt();
        System.out.println("Enter the target weight");
		int weight = sc.nextInt();
        int[] w = new int[n];
        System.out.println("Enter the weights of the elements");
        for(int i = 0; i<n; i++)
            w[i] = sc.nextInt();
        int[][] mat = new int[n+1][weight+1];
        for (int i = 1; i<=n; i++){
            for(int j=0; j<= weight; j++){
                if(w[i-1] > j){
                    mat[i][j] = mat[i-1][j];
                }
                else {
                    mat[i][j] = Math.max(mat[i-1][j], w[i-1]+mat[i-1][j-w[i-1]]);
                }
            }
        }
        System.out.println("The max value is " + mat[n][weight]);
        sc.close();
	}
}