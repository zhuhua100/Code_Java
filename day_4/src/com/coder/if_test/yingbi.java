package com.coder.if_test;

import java.util.Scanner;

public class yingbi {
    public static void main(String[] args){
        //猜硬币正反面的游戏
        //获取随机数
        double num=Math.random()*2;
        System.out.println(num);
        int x=(int)num;
        Scanner scanner=new Scanner(System.in);
        System.out.println("请输入0或1:");
        int y=scanner.nextInt();
        if(x==y){
            System.out.println("你和机器猜的一样。");
        }
        else{
            System.out.println("你和机器猜的不一样");
        }
    }
}
