package scanner_class;

import java.util.Scanner;

public class c1_FactorialNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter your number: ");
        int n=input.nextInt();
        int fact=1;
        for (int i=2;i<=n ; i++){
            fact *=i;
        }
        System.out.println(fact);
    }

}
