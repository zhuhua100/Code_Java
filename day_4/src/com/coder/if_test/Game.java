package com.coder.if_test;

import java.util.Objects;
import java.util.Scanner;

public class Game {
    public static void main(String[] args){
        //石头剪刀布游戏
        //石头为0，剪刀为1，布为2
        double d=Math.random();
        int ram=(int)(d*3);
        System.out.println(ram);
        Scanner scanner=new Scanner(System.in);
        System.out.println("这是石头剪刀布游戏，请出手：");
        String sen=scanner.nextLine();
        int a = -1;
        if(Objects.equals(sen, "石头")){
            a=0;
        }
        else if(Objects.equals(sen, "剪刀")){
            a=1;
        }
        else if(Objects.equals(sen, "布")){
            a=2;
        }
        else{
            System.out.println("你输入的是什么鬼。");
        }
        if(a==0){
            if(ram==0){
                System.out.println("平局。");
            }
            else if(ram==1){
                System.out.println("赢了。");
            }
            else{
                System.out.println("输了。");
            }
        }
        else if(a==1){
            if(ram==0){
                System.out.println("输了。");
            }
            else if(ram==1){
                System.out.println("平局。");
            }
            else{
                System.out.println("赢了。");
            }
        }
        else if(a==2){
            if(ram==0){
                System.out.println("赢了。");
            }
            else if(ram==1){
                System.out.println("输了。");
            }
            else{
                System.out.println("平局。");
            }
        }
    }
}
