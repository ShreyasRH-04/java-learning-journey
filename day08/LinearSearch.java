package day08;

import java.util.Scanner;

public class LinearSearch {

    public static int linearSearch(int[] arr, int key){
        for(int i=0; i<arr.length; i++){
            if(arr[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int[] num = {2,45,67,77,11,56,87,95};
        System.out.print("Enter number to search: ");
        int key = sc.nextInt();

        int pos = linearSearch(num, key);
        if(pos == -1){
            System.out.println("Number not found!");
        } else {
            System.out.println(key+" number found at index "+pos);
        }
    }
}
