package Recursion;
import java.util.*;


public class StringsBasicsMore {
    static void main(String[] args) {
        String s = "krushna";
        change(s);
        System.out.println(s);  // krushna print hoga fun ko call kiya to bhi kyu ki not pass by reference hit hai single string

        String[] st = {"komal" , "sarthak", "Aishwarya" , "ram", "govind"};
        for(int i = 0; i < st.length; i++){
            System.out.print(st[i] + " ");
        }

        System.out.println(" ");

        List<String> ls = new ArrayList<> ();
        ls.add("Krushna");
        ls.add("kashish");
        ls.add("shilpa");
        ls.add("shreya");
        ls.add("Hariom");
        ls.add("pavan");
        System.out.println(ls);
        change2(ls);
        System.out.println(ls);   //  String ke Arraylist main change hoga kyu ki pass by reference hota hai


    }
    static void change2(List<String> ls) {
        ls.add("Aishwarya");
    }
    static void change(String s){
        s = "kadam";

    }
}
