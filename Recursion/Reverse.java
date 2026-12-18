package Recursion;

public class Reverse {
    // using void data type reverse the number
//    static void  reverse(int n, int r) {
//        if (n == 0 ) {
//            System.out.println(r);
//            return;
//        };
//        reverse(n / 10, r * 10 + n%10);
//    }

    // Using the int return typer reverse num

    static int reverse(int n, int r) {
        if (n == 0 ) return r;
        return reverse(n / 10, r * 10 + n%10);
    }



    static void main(String[] args) {
       int n = 2486;
//       int r = 0;
//       while(n!=0){
//           r *= 10;
//           r += (n%10);
//           n /= 10;
//       }
//       System.out.println(r);
       // reverse(n, 0);  ---> for void data type
        System.out.println(reverse(n, 0));  // ---> for int data type
    }
}
