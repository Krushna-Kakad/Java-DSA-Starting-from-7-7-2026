//Calculate the area and circumference of a circle (input: radius).

import java.util.Scanner;
public class Circle {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the radius of the circle: ");
        double radius=sc.nextDouble();
        double area=3.14*radius*radius;
        double circumference=2*3.14*radius;
        System.out.println("Area of the circle: " + area);
        System.out.println("Circumference of the circle: " + circumference);
        sc.close();
    }
}
