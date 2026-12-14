package Recursion;

import java.util.Scanner;

public class PrintNToN {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int m = 2;
        printNtoN(n);
        PrintNToN(m);
    }

    static void printNtoN(int m){
        if(m==0) return ;
        System.out.print(m+ " ");
        printNtoN(m-1);
        if(m!=1) {
            System.out.print(m + " ");
        }
    }

    // Q. print the number decreasing and increasing ( 5 4 3 2 1 1 2 3 4 5)
    static void printNtoN(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        printNtoN(n-1);
        System.out.print(n + " ");
    }


}
