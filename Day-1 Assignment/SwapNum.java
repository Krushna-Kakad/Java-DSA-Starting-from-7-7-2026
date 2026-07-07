/*
Swap two numbers:

Using a third variable
Without using a third variable
*/

import java.util.Scanner;
public class SwapNum {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        //Using a third variable
        int temp=a;
        a=b;
        b=temp;
        System.out.println("After swapping (using third variable): a = " + a + ", b = " + b);
        
        //Without using a third variable
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("After swapping (without using third variable): a = " + a + ", b = " + b);
        
        sc.close();
    }
}
