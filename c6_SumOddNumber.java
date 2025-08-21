package scanner_class;

import java.util.Scanner;

public class c6_SumOddNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter Your number ");
        int n=input.nextInt();

        for(int i=0; i <= 10; i++){
            if(i%2 != 0){
                n += i;
            }
        }
        System.out.println(n);
    }

}
