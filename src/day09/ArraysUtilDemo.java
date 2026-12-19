package day09;

import java.util.Arrays;

public class ArraysUtilDemo {
    public static void main(String[] args){
        int[] a = {5, 3, 9, 1, 7};

        System.out.println(Arrays.toString(a));

        Arrays.sort(a);
        System.out.println(Arrays.toString(a));

        int idx = Arrays.binarySearch(a, 9);
        System.out.println("Index of 9: " + idx); // 4 (after sorting)

        // Fill every slot with one value
        int[] zeros = new int[5];
        Arrays.fill(zeros, 7);
        System.out.println(Arrays.toString(zeros));

        int[] copy = Arrays.copyOf(a, a.length);
        int[] part = Arrays.copyOfRange(a, 1, 4);

        // Compare Contents
        System.out.println(Arrays.equals(a, copy));   // true (compare contents element by element)
        System.out.println(a == copy);                // false (different arr objects) (compare element ref obj)

        int[][] m = { {1,2}, {3,4} };
        System.out.println(Arrays.deepToString(m)); // print multidimensional array
    }
}