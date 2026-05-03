package shuzu;

import java.util.Arrays;

public class arr0 {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6};
        System.out.println(Arrays.toString(a));
        System.out.println("---------");
        int[] num=new int[5];
        num[0]=150;
        //System.out.println(num[0]);
        //Arrays.fill(num,100);
        num[4]=100;
        //起始位置包含，结束位置不包含
        Arrays.fill(num,1,4,200);
        System.out.println(Arrays.toString(num));
    }
}
