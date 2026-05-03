package staticc;

public class ren {
    private ren(){}
    private static ren ren=new ren();
    public static ren getInstance(){
        return ren;
    }
    public  ren(int a){
        this();
    }
}
class ren1{
    private ren1(){}
    private static ren1 ren1;
    public static ren1 getInstance(){
        if(ren1==null){
            ren1=new ren1();
            return ren1;
        }
    }
}
