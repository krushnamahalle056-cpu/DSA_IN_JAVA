package Recursion;

import java.util.*;

public class SubsetQue {
    static void main(String[] args) {
        String s = "abc";
        List<String> list = new ArrayList<>();
        subset(" ", s, 0, list);
        Collections.sort(list);
        System.out.println(list);

    }
    static void subset(String ans, String s , int idx ,List<String> list){
        if(idx==s.length()){
            list.add(ans);
            return ;
        }
        char ch = s.charAt(idx);
        subset(ans+ch, s,  idx+1,list);
        subset(ans , s,  idx+1,list);
    }
}
