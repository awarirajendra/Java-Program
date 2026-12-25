import java.util.Scanner;
public class Angle
{
public static void main(String args[])
{
Scanner scanner=new Scanner(System.in);
System.out.print("enter the first angle");
int angle1=scanner.nextInt();
System.out.print("enter the second angle");
int angle2=scanner.nextInt();
int angle3=(180-(angle1+angle2));
System.out.print("third angle of triangle: "+angle3);
}
}
