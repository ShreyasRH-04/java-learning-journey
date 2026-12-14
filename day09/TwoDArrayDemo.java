package day09;

public class TwoDArrayDemo {
    public static void main(String[] args){
        int[][] grid = new int[3][4];
        grid[0][0] = 5;
        grid[2][3] = 9;

        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        System.out.println(matrix[1][2]);  // 6
        System.out.println(matrix.length); // 3 (no. of row)
        System.out.println(matrix[0].length); // 3 (no. of columns)

        for (int i=0; i<matrix.length; i++) {
            for (int j=0; j<matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

       int sum = 0;
        for (int[] row : matrix) {
            for (int val : row) {
                sum += val;
            }
        }
        System.out.println("Sum: " + sum);
    }
}