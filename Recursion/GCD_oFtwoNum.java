package Recursion;

import java.util.Scanner;

public class GCD_oFtwoNum {
    static void main(String[] args) {
        // for finding HCF
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int a = sc.nextInt();
        System.out.println("Enter a number: ");
        int b = sc.nextInt();
        int k = 0;
        for(int i = 1; i <= Math.min(a,b); i++){
            if(a % i == 0 && b %i == 0)  k = i;
        }
        System.out.println(k);
    }
}
