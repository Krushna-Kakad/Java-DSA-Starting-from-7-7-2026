//Calculate the percentage of five subjects

import java.util.Scanner;
public class Percentage {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter marks for five subjects:");
        double subject1=sc.nextDouble();
        double subject2=sc.nextDouble();
        double subject3=sc.nextDouble();
        double subject4=sc.nextDouble();
        double subject5=sc.nextDouble();
        double total=subject1+subject2+subject3+subject4+subject5;
        double percentage=(total/500)*100;
        System.out.println("Percentage: " + percentage);
        sc.close();
    }
}
