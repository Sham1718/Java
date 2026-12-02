package org.dsa.Stack;

import java.util.Stack;

public class ParenthesesStack {
    public static boolean para(String s){
        Stack<Character> para=new Stack<>();
        for (int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if (ch=='('||ch=='{'||ch=='['){
                para.push(ch);
            }else {
                if (para.isEmpty()){
                    return false;
                }
                char top=para.pop();
                if (ch==')'&&top!='(') return false;
                if (ch=='}'&&top!='{') return false;
                if (ch==']'&&top!='[') return false;
            }
        }
        return para.isEmpty();
    }

    public static void main(String[] args){
        String s="[{}]";
        String b="[}[])";
        System.out.println(para(s));
        System.out.println(para(b));
    }
}
