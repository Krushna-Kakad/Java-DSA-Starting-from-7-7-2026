/*
Read two integers and print:

Sum
Difference
Product
Quotient
Remainder
*/

import java.util.Scanner;

public class MathOperations{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two integers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("Sum: " + (a + b));
        System.out.println("Difference: " + (a - b));
        System.out.println("Product: " + (a * b));
        System.out.println("Quotient: " + (a / b));
        System.out.println("Remainder: " + (a % b));
        sc.close();
    }
}
