package scanner_class;

import java.util.Scanner;

public class c4_Name {
    public static void main(String[] args) {
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Please enter your name ");
//        String name=sc.nextLine();
//        System.out.println("welcom "+ name + " coding ");


        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any number");
        int a=sc.nextInt();
        if(a%2==0){
            System.out.println("it is a odd number");
        }
        else{
            System.out.println("it is a even number");
        }
    }
}
