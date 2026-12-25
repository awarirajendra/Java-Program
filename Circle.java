import java.util.Scanner;
public class Circle
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("Enter the radius of circle");
double radius=scanner.nextDouble();
double diameter=2*radius;
double area=Math.PI*radius*radius;
double circumference=2*Math.PI*radius;
System.out.printf("Diameter=%.2f\n",diameter);
System.out.printf("Area=%.2f\n",area);
System.out.printf("Circumference=%2f\n",circumference);
scanner.close();
}
}