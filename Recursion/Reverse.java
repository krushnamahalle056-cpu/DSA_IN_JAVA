package Recursion;

public class Reverse {
    static void  reverse(int n, int r) {
        if (n == 0 ) System.out.println(r);;
        reverse(n / 10, r * 10);
    }
//    static void main(String[] args) {
//       int n = 2456;
//       System.out.print(reverse(r,0);
//    }
}
