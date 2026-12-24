package day14;

public class RecursionPrograms {

    static long sumOfDigits(int n) {
        if(n==0) {
             return 0;
        }
        return (n%10) + sumOfDigits(n/10);
    }

    static int fib(int n) {
        if(n<=1) {
            return 1;
        }
        return fib(n-1) + fib(n-2);
    }

    static int power(int base, int exp) {
        if(exp == 0) {
            return 1;
        }
        return base * power(base, exp - 1);
    }

    static int binarySearch(int[] arr, int target, int low, int high) {
        if(low > high) {
            return -1;
        }
        int mid = low + (high-low) / 2;   // safe middle calculation;

        if(arr[mid] == target) {
            return mid;
        } else if(target < arr[mid]) {
            return binarySearch(arr, target, low, mid-1);
        } else {
            return binarySearch(arr, target, mid+1, high);
        }
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigits(1234));     // 10
        System.out.println(fib(5));                // 8
        System.out.println(power(5,2));     // 25
        int[] sorted = {2, 5, 8, 12, 16, 23, 38};
        System.out.println(binarySearch(sorted, 23,0,sorted.length-1));     // 5
    }
}