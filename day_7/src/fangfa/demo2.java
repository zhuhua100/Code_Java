package fangfa;

import java.util.Scanner;

//计算三角形，圆形和矩形的面积
public class demo2 {
    public static void main(String[] args) {
        System.out.println("请问你要计算什么图形的面积？圆，矩形还是三角形？");
        Scanner scanner=new Scanner(System.in);
        String sen=scanner.nextLine();
        tuxing(sen);
    }

    //计算圆形面积
    public static void area(double a){
        double PI=3.1415926;
        System.out.println("你要计算的圆的面积是"+PI*a*a);
    }

    //计算矩形面积
    public static void area(double a,double b){
        System.out.println("你要计算的矩形的面积是"+a*b);
    }

    //计算三角形面积
    public static void area(double a,double b,double c){
        if(a+b<=c||a+c<=b||b+c<=a){
            System.out.println("你输入的数值不能组成三角形！");
            return;
        }
        double s=(a+b+c)/2;
        double result=s*(s-a)*(s-b)*(s-c);
        result = Math.sqrt(result);
        System.out.println("你要计算的三角形的面积是"+result);
    }

    //判断计算什么图形的面积
    public static void tuxing(String a){
        Scanner scanner=new Scanner(System.in);
        switch(a){
            case "圆形":
            case "圆":
                System.out.println("请输入圆的直径或半径（半径格式为xx/1，直径为xx/2）：");
                String sen= scanner.next();
                String[] parts = sen.split("/");
                double firstPart=Double.parseDouble(parts[0]);
                int lastPart = Integer.parseInt(parts[1]);
                if(lastPart==1){
                    area(firstPart);
                }
                else if(lastPart==2){
                    area(firstPart/2);
                }
                else{
                    System.out.println("出错啦！！");
                }
                break;
            case "矩形":
            case "长方形":
                System.out.println("请输入矩形的长和宽（顺序任意）：");
                double len1= scanner.nextDouble();
                double len2= scanner.nextDouble();
                area(len1,len2);
                break;
            case "正方形":
                System.out.println("请输入正方形的边长：");
                double len3= scanner.nextDouble();
                area(len3,len3);
                break;
            case "三角形":
                System.out.println("请输入三角形的三条边长：");
                double len4= scanner.nextDouble();
                double len5= scanner.nextDouble();
                double len6= scanner.nextDouble();
                area(len4,len5,len6);
                break;
            default:
                System.out.println("请输入已有图形，谢谢。");
                break;
        }
    }
}
