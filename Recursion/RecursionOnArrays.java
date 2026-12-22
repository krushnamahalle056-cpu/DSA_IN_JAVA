package Recursion;

import org.w3c.dom.ls.LSOutput;

public class RecursionOnArrays {
    static void main(String[] args) {
        int[] arr = {3,4,7,34,56,67,55,46};
        printArray(arr, 0);
        System.out.println(" ");
        printReverseArray(arr,0);
    }

    // print array
    static void printArray(int[] arr , int inx){
        if(inx==arr.length) return;
        System.out.print(arr[inx]+" ");
        printArray(arr, inx+1);
    }

    // print reverse array fun
    static void printReverseArray(int[] arr , int inx){
        if(inx==arr.length) return;
        printReverseArray(arr, inx+1);
        System.out.print(arr[inx]+" ");
    }

}
