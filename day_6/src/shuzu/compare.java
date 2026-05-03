package shuzu;

import java.util.Arrays;

public class compare {
    public static void main(String[] args) {
        int[] a0={1,2,3,4,5};
        int[] a1={1,2,3,4};
        int[] a2={1,2,3,6};
        System.out.println("比较a0和a1"+ Arrays.compare(a0,a1));
        System.out.println("比较a0和a2"+ Arrays.compare(a0,a2));
        System.out.println("比较a1和a2"+ Arrays.compare(a1,a2));
    }
}
