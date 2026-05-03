package while_demo;

import java.util.Scanner;

//猜商品价格，价格区间为1-100.
public class Guess {
    public static void main(String[] args) {
        int num=(int)(Math.random()*100+1);
        System.out.println("这是一个猜商品价格的游戏。");
        Scanner scanner=new Scanner(System.in);
        do{
            System.out.println("请输入您猜的价格：");
            int price=scanner.nextInt();
            if(price>num){
                System.out.println("您猜大了。\n");
            }
            else if(price<num){
                System.out.println("您猜小了。\n");
            }
            else{
                System.out.println("恭喜您猜对了！");
                break;
            }
        }while(true);
    }
}
