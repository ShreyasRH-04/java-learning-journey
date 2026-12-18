package day09;
import java.util.Arrays;

public class BonusTask {

    static int SumOfDiagonal(int[][] m) {
        int sum = 0;
        for(int i=0; i<m.length; i++) {
            sum += m[i][i];
        }
        return sum;
    }

    static int[] rowSums(int[][] m) {
        int[] res = new int[m.length];

        for(int i=0; i<m.length; i++){
            int sum = 0;
            for(int j=0; j<m[i].length; j++){
                sum += m[i][j];
            }
            res[i] = sum;
        }
        return res;
    }

    static int[] colSum(int[][] m) {
        int[] res = new int[m[0].length];

        for(int j=0; j<m[0].length; j++){
            int sum = 0;
            for(int i=0; i<m.length; i++){
                sum += m[i][j];
            }
            res[j] = sum;
        }
        return res;
    }

    static int[][] matrixMulti(int[][] a, int[][] b){
        int[][] res = new int[a.length][b[0].length];

        for(int i=0; i<a.length; i++) {
            for (int j=0; j<b[0].length; j++) {
                for(int k=0; k<a[0].length; k++){
                    res[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return res;
    }

    public static void main(String[] args){
        int[][] a = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        int[][] b = {
                {9, 8, 7},
                {6, 5, 4},
                {3, 2, 1}
        };

        System.out.println("sum of the main diagonal: " + SumOfDiagonal(a));

        System.out.println("Row sum: " + Arrays.toString(rowSums(a)));
        System.out.println("Column sum: " + Arrays.toString(colSum(a)));

        System.out.println("Matrix Multiplication: " + Arrays.deepToString(matrixMulti(a, b)));
    }
}