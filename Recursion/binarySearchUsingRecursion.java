package Recursion;

public class binarySearchUsingRecursion {

    // Binary Search Using Recursion
//    static void main(String[] args) {
//        int[] arr= {3,4,6,22,44,55,66,77,78};
//        int target=77;
//        System.out.println(helper(arr , target, 0, arr.length-1));
//    }
//
//    static int helper(int[] arr, int target, int s , int end){
//        if(s>end) return -1;
//        int mid =  s + (end-s)/2;
//        if(arr[mid] == target) return arr[mid];
//        if(arr[mid] > target) return helper(arr, target,s, mid-1);
//        else return helper(arr, target,mid+1,end);
//    }

    // Binary Search Using Recursion but first ref ele select

    static void main(String[] args) {
        int[] arr= {3,4,6,22,22,44,55,66,77,77,77,77,78};
        int target=22;
        System.out.println(helper(arr , target, 0, arr.length-1));
    }

    static int helper(int[] arr, int target, int s , int end){
        if(s>end) return -1;
        int mid =  s + (end-s)/2;
        if(arr[mid] == target) {
            if(mid == 0 || arr[mid-1] != target) return mid;
            else return helper(arr, target,s, mid-1);
        }
        if(arr[mid] > target) return helper(arr, target,s, mid-1);
        else return helper(arr, target,mid+1,end);
    }


}
