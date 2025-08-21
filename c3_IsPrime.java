package scanner_class;

import java.util.Scanner;

public class c3_IsPrime {
    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        System.out.println("Please enter your number: ");
        int num=input.nextInt();
        boolean prime=isPrime(num);
        if(prime){
            System.out.println("is a prime number ");
        }
        else{
            System.out.println("is not a prime Number");
        }
    }

    public static boolean isPrime(int num){
        int i=2;
        while (i <num) {
            if (num%i==0){
                return false;
            }
            i++;
        }
        return true;
    }
}
