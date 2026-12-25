import java.util.Scanner;
public class Rectangle
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter the length of rectangle");
double length=scanner.nextDouble();
System.out.print("enter the breadth of the rectangle");
double breadth=scanner.nextDouble();
double area=length*breadth;
System.out.println("Area of the rectangle="+area);
scanner.close();
}
}