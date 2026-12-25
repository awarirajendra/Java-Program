import java.util.*;
public class Triangle
{
public static void main(String x[])
{
Scanner sc=new Scanner(System.in);
System.out.println("enter a three angle of a triangle");
int a=sc.nextInt();
int b=sc.nextInt();
int c=sc.nextInt();
if(a+b+c==180)
{
System.out.println("the triangle is valid");
}
else
{
System.out.println("the triangle is not a valid");
}
}
}
