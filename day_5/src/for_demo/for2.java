package for_demo;

public class for2 {
    static void main(String[] args) {
        the:
        for(int i=1;i<=10;i++){
            for(int j=1;j<=10;j++){
                System.out.println("i为"+i+",j为"+j+"。");
                if(j==4){
                    continue the;
                }
            }
        }
    }
}
