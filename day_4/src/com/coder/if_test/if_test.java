package com.coder.if_test;

import java.util.Scanner;

public class if_test {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("请录入一个整数");
        int num=scanner.nextInt();
        boolean a=(num%2==0);
        if(a==true){
            System.out.println("此数为偶数。");
        }
        else{
            System.out.println("此数为奇数。");
        }
    }
}
