package Recursion;

public class RecursionOnArrays {
    static void main(String[] args) {
        int[] arr = {3,4,7,34,56,67,55,46};
        printArray(arr, 0);
    }
    static void printArray(int[] arr , int inx){
        if(inx==arr.length) return;
        System.out.print(arr[inx]+" ");
        printArray(arr, inx+1);
    }

}
