package for_demo;

//躲7游戏   1-100输出，遇7喊过，其余喊数字
public class for1 {
    public static void main(String[] args) {
        for(int i=1;i<=100;i++){
            if(i%7==0||i/10==7||i%10==7){
                System.out.println("过！！！");
            }
            else{
                System.out.println(i);
            }
        }
    }
}
