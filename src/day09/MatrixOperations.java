package day09;

public class MatrixOperations {

    static void printMatrix(int[][] res){
        for(int[] row : res){
            for(int val : row){
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static int[][] addMatrices(int[][] a, int[][] b) {
    int[][] res = new int[a.length][a[0].length];

        for (int i=0; i<a.length; i++) {
            for (int j=0; j<a[i].length; j++) {
                res[i][j] = a[i][j] + b[i][j];
            }
        }
        return res;
    }

    static int[][] transpose(int[][] m){
        int[][] res = new int[m[0].length][m.length];

        for (int i=0; i<m.length; i++) {
            for (int j=0; j<m[i].length; j++) {
                res[j][i] = m[i][j];
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] a = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int[][] b = {
                {2,3,4},
                {3,4,5},
                {5,6,7}
        };

        int[][] res = addMatrices(a, b);
        printMatrix(res);

        int[][] tranposeMatrix = transpose(a);
        printMatrix(tranposeMatrix);
    }
}
