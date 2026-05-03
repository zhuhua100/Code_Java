package while_demo;

public class WhileTest1 {
    public static void main(String[] args) {
        //一个打怪兽游戏
        //玩家300血量，怪兽500血量
        //玩家的攻击力为5-8之间，怪兽的攻击力为3-5之间
//        double n1=Math.random()*(2+1);
//        double n2=Math.random()*(3+1);
//        int wblood=(int)(n2+5);
//        int gblood=(int)(n1+3);
//        System.out.println("玩家的血量为"+wblood);
//        System.out.println("怪兽的血量为"+gblood);
        int p = (int)(Math.random()*(110+1)+300);
        int q = (int)(Math.random()*(100+1)+500);
        System.out.println("玩家的血量为"+p+"。"+"\n"+
                           "怪兽的血量为"+q+"。");
        int num=1;
        System.out.println("------------------");
        while(q>0&&p>0){
            System.out.println("第"+num+++"个回合。");

            int qb = (int)(Math.random()*(2+1)+3);
            int pb = (int)(Math.random()*(3+1)+5);
            System.out.println("玩家攻击力为"+pb+"。");
            System.out.println("怪兽攻击力为"+qb+"。"+"\n");

            q=q-pb;
            System.out.println("玩家攻击了怪兽。");
            if(q>0) {
                System.out.println("现在怪兽剩" + q + "点血。\n");
            }else{
                System.out.println("怪兽死了。");
            }

            if(q>0) {
                p = p - qb;
                System.out.println("怪兽攻击了玩家。");
            }
                if(p>0) {
                    System.out.println("现在玩家剩" + p + "点血。\n");
                }else{
                    System.out.println("玩家死了。");
                }
            System.out.println("------------------");
        }

        System.out.println("\n");
        if(q > 0 && p <= 0) System.out.println("玩家输了。");
        else if(p > 0 && q <= 0) System.out.println("玩家赢了。");
        else if(p <= 0 && q <= 0) System.out.println("两败俱伤。");
        else System.out.println("出错啦。");

        num--;
        System.out.println("共对局"+num+"场。");
    }
}
