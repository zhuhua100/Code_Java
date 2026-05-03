package fangfa;

public class demo1 {
    public static void main(String[] args) {
        System.out.println("2的3次方是"+pow(2,3));
        System.out.println(ceil(3.5));
        double[] a={1,2,3,4,5,6,7,8,9};
        System.out.println(sum(a));
    }

    //实现a的b次方的计算
    public static int pow(int a,int b){
        int sum=1;
        for(int i=1;i<=b;i++){
            sum*=a;
        }
        return sum;
    }

    //实现求大于等于给定浮点数的最小整数
    public static int ceil(double a){
        int num=(int)a;
        if(num>=a){
            return num;
        }
        return num+1;
    }

    //求一组数字的和
    public static double sum(double[] a){
        double num=0;
        for(int i=0;i<a.length;i++){
            num+=a[i];
        }
        return num;
    }
}
