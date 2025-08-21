package scanner_class;

import java.util.Scanner;

public class c5_PrimScan {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter any Nunmber");
        int n=sc.nextInt();
        int count=0;
        for (int i=2;i<n;i++){
            if(n%i==0){
                count++;
            }
        }
        if(count==0){
            System.out.println("Its Prime Number");
        }
        else{
            System.out.println("Its Not Prime Number");
        }
    }
}
