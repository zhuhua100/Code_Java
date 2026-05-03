package shuzu;

import java.util.Arrays;

public class copy {
    public static void main(String[] args) {
        int[] sen=new int[]{0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,171,81,9,20};
//        int[] copy1= Arrays.copyOf(sen,4);
//        System.out.println(Arrays.toString(copy1));
//        System.out.println("----------");
//        int[] copy2= Arrays.copyOf(sen,10);
//        System.out.println(Arrays.toString(copy2));
//        System.out.println("----------");
        int[] copy3=Arrays.copyOfRange(sen,0,45);
        System.out.println(Arrays.toString(copy3));
        Arrays.sort(copy3);
        System.out.println("15的位置在"+Arrays.binarySearch(copy3,15));
    }
}
