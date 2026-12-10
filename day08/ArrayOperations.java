package day08;

public class ArrayOperations {

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    static int findMax(int[] arr){
        int max = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }
        return max;
    }
    static int findMin(int[] arr) {
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        return min;
    }
    static void reverseArray(int[] arr){
        int left = 0, right = arr.length-1;

        while(left < right){
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }
    public static void main(String[] args){
        int[] num = {64, 34, 25, 12, 22, 11, 90};

        bubbleSort(num);
        System.out.print("Sorted array: ");
        for(int n : num){
            System.out.print(n+ " ");
        }

        System.out.println("\nLargest element = "+ findMax(num));
        System.out.println("Smallest element = "+ findMin(num));

        reverseArray(num);
        System.out.print("Reversed array: ");
        for(int n : num){
            System.out.print(n+ " ");
        }
    }
}