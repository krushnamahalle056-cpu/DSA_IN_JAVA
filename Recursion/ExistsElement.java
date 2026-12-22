package Recursion;

import java.util.Scanner;

public class ExistsElement {
    static void main(String[] args) {
        int[] arr = {2,4,5,7,8,45,65,45};
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the ele: ");
        int ele = sc.nextInt();
        System.out.println(exists(arr,ele,0));
    }

    static boolean exists(int[] arr, int ele, int index){
        // By using while loop
//        while(index<arr.length){
//            if(arr[index]==ele) return true;
//            index++;
//        }
        // By using recurtion
        if(arr[index] == ele) return true;
        if(index>=arr.length-1) return false;
        return exists(arr,ele,index+1);
    }
}
