package day05;

import java.util.Scanner;

public class Diamond {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.print("What height of Pyramid do you want? ");
        int n = sc.nextInt();

        for(int i=0; i<=n; i++){
            for(int j=0; j<n-i; j++){   // Prints Spaces
                System.out.print(" ");
            }
            for(int k=0; k<2*i-1; k++) {    // Prints Star
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=n-1; i>=0; i--){
            for(int j=0; j<n-i; j++){   // Prints Spaces
                System.out.print(" ");
            }
            for(int k=0; k<2*i-1; k++) {  // Prints Star
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}
