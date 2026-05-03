package com.coder.if_test;

import java.util.Scanner;

public class if_else_if {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入三个数字:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        if (a > b) {
            if (a > c) {
                if (b > c) {
                    System.out.println("数字依次是" + a + ' ' + b + ' ' + c);
                } else {
                    System.out.println("数字依次是" + a + ' ' + c + ' ' + b);
                }
            }
            if (a < c) {
                System.out.println("数字依次是" + c + ' ' + a + ' ' + b);
            }
        } else {
            if (a > c) {
                System.out.println("数字依次是" + b + ' ' + a + ' ' + c);
            } else {
                if (b < c) {
                    System.out.println("数字依次是" + c + ' ' + b + ' ' + a);
                } else {
                    System.out.println("数字依次是" + b + ' ' + c + ' ' + a);
                }
            }
        }
    }
}
