package switch_demo;

public class Switch_demo1 {
    public static void main(String[] args){
        int x=4;
        switch(x){
            case 1:
                System.out.println("路线一");
                break;
            case 2:
                System.out.println("路线二");
                break;
            case 3:
                System.out.println("路线三");
                break;
            default:
                System.out.println("错啦");
        }
    }
}
