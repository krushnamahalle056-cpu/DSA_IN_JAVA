package Recursion;

import java.util.Scanner;

public class countways {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter a number : ");
        int n=sc.nextInt();
        System.out.println(countWays(n));

    }
    static int countWays(int n){
//        if(n==0) return 0;
//        if(n==1) return 1;
//        if(n==2) return 2;
        if(n<=2) return n;
        // if not understand then dry run
        return countWays(n-1)+countWays(n-2);
    }
}
