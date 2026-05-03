package switch_demo;

import java.util.Scanner;

public class Switch_month {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("请输入一个月份：");
        int month=scanner.nextInt();
        switch(month){
            case 1:
            case 2:
            case 3:
                System.out.println("春天");
                break;
            default:
                System.out.println("你输入错了。");
                break;
        }
    }
}
