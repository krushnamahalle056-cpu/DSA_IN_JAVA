package Recursion;

import java.util.Scanner;

public class countways {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        countWays(n);

    }
    static int countWays(int n){
        if(n==1) return 1;
        if(n==2) return 2;
        return countWays(n-1)+countWays(n-2);
    }
}
