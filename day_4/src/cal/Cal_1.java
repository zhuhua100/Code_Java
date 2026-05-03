package cal;

import java.util.Scanner;

public class Cal_1 {
    static void main(String[] args) {
        System.out.println("请依次输入整数运算表达式。");
        Scanner scanner=new Scanner(System.in);
        int a=scanner.nextInt();
        String b=scanner.next();
        int c=scanner.nextInt();
        switch(b){
            case "+":
                System.out.println("="+(a+c));
                break;
            case "-":
                System.out.println("="+(a-c));
                break;
            case "*":
                System.out.println("="+(a*c));
                break;
            case "/":
                if(c==0){
                    System.out.println("除数不能为0.");
                    break;
                }
                System.out.println("="+(a/c));
                break;
            default:
                System.out.println("出错啦！！！");
        }
    }
}
