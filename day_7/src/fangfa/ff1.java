package fangfa;

public class ff1 {
    public static void main(String[] args) {
        System.out.println("欢迎来到王者荣耀。");
        System.out.println("开始攻击防御塔。");
        attack_tower();
        System.out.println("Victory!");
    }
    public static void attack_tower(){
        product();
        move();
        attack();
    }
    public static void product(){
        System.out.println("叮叮叮");
        System.out.println("生产一个小兵。");
    }
    public static void move(){
        System.out.println("哗哗哗");
        System.out.println("小兵前进。");
    }
    public static void attack(){
        System.out.println("哈哈哈");
        System.out.println("小兵攻击防御塔。");
    }
}
