package scanner_class;

import java.util.Scanner;

public class c8_Swap_Scan {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a");
        int a= sc.nextInt();
        System.out.println("Enter the value of b");
        int b=sc.nextInt();
        a=a-b;
        b=a+b;
        a=b-a;
        System.out.println("a="+a);
        System.out.println("b="+b);
    }
}
